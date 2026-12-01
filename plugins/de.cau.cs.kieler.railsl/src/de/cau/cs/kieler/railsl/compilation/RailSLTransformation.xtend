/*
 * KIELER - Kiel Integrated Environment for Layout Eclipse RichClient
 * 
 * http://rtsys.informatik.uni-kiel.de/kieler
 * 
 * Copyright ${year} by
 * + Kiel University
 *   + Department of Computer Science
 *     + Real-Time and Embedded Systems Group
 * 
 * This code is provided under the terms of the Eclipse Public License (EPL).
 */

package de.cau.cs.kieler.railsl.compilation

import com.google.inject.Inject
import de.cau.cs.kieler.annotations.extensions.AnnotationsExtensions
import de.cau.cs.kieler.kexpressions.Expression
import de.cau.cs.kieler.kexpressions.PriorityProtocol
import de.cau.cs.kieler.kexpressions.ValuedObject
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsCreateExtensions
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsDeclarationExtensions
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsValuedObjectExtensions
import de.cau.cs.kieler.kexpressions.keffects.extensions.KEffectsExtensions
import de.cau.cs.kieler.kicool.compilation.Processor
import de.cau.cs.kieler.kicool.compilation.ProcessorType
import de.cau.cs.kieler.kicool.kitt.tracing.Traceable
import de.cau.cs.kieler.railsl.extensions.RailSLExtensions
import de.cau.cs.kieler.railsl.railSL.Block
import de.cau.cs.kieler.railsl.railSL.BlockEnd
import de.cau.cs.kieler.railsl.railSL.ConditionalStatement
import de.cau.cs.kieler.railsl.railSL.ContactEvent
import de.cau.cs.kieler.railsl.railSL.ContactWaitStatement
import de.cau.cs.kieler.railsl.railSL.CrossingStatement
import de.cau.cs.kieler.railsl.railSL.LightStatement
import de.cau.cs.kieler.railsl.railSL.ParallelStatement
import de.cau.cs.kieler.railsl.railSL.PointStatement
import de.cau.cs.kieler.railsl.railSL.RailProgram
import de.cau.cs.kieler.railsl.railSL.RailSegment
import de.cau.cs.kieler.railsl.railSL.Statement
import de.cau.cs.kieler.railsl.railSL.TimeWaitStatement
import de.cau.cs.kieler.railsl.railSL.TrackStatement
import de.cau.cs.kieler.sccharts.ControlflowRegion
import de.cau.cs.kieler.sccharts.Region
import de.cau.cs.kieler.sccharts.SCCharts
import de.cau.cs.kieler.sccharts.SCChartsFactory
import de.cau.cs.kieler.sccharts.State
import de.cau.cs.kieler.sccharts.extensions.SCChartsActionExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsControlflowRegionExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsStateExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsTransitionExtensions
import de.cau.cs.kieler.annotations.AnnotationsFactory
import java.util.ArrayList
import java.util.HashMap
import de.cau.cs.kieler.kexpressions.KExpressionsFactory
import de.cau.cs.kieler.kexpressions.ValueType
import de.cau.cs.kieler.kexpressions.OperatorType

/**
 * Transforms a RailSL model to an SCChart.
 * 
 * @author Philip Eumann (peu) - stu121235@mail.uni-kiel.de
 * 
 */
class RailSLTransformation extends Processor<RailProgram, SCCharts> implements Traceable {

    override getId() {
        return "de.cau.cs.kieler.railsl.railsl"
    }
    
    override getName() {
        "RailSL"
    }
    
    override getType() {
        ProcessorType.EXOGENOUS_TRANSFORMATOR
    }
        
    override process() {
        val model = getModel
        val state = model.railSLtoSCChart
        var test = valObjects
        val scc = SCChartsFactory.eINSTANCE.createSCCharts
        scc.rootStates += state
        
        model = scc
    }

    /*************************************************************************
     * I N J E C T I O N S ***************************************************
     *************************************************************************/
     
    @Inject extension KExpressionsCreateExtensions
    @Inject extension KExpressionsDeclarationExtensions
    @Inject extension KExpressionsValuedObjectExtensions
    @Inject extension KEffectsExtensions
    @Inject extension AnnotationsExtensions
    @Inject extension RailSLExtensions
    @Inject extension SCChartsControlflowRegionExtensions
    @Inject extension SCChartsStateExtensions
    @Inject extension SCChartsActionExtensions
    @Inject extension SCChartsTransitionExtensions

    /*************************************************************************
     * F I E L D S ***********************************************************
     *************************************************************************/
    
    /**
     * The speed value for slow driving
     */
    public static val SPEED_SLOW = 45;

    /**
     * The speed value for full speed driving
     */
    public static val SPEED_FULL = 120;

    /**
     * Maps variable names in the top-level SCChart to their corresponding @code{ValuedObjects}.
     */
    static var valObjects = new HashMap<String, ValuedObject>()

    /**
     * The number of segments that exist in the railway installation.
     */
    public static val NUM_OF_SEGMENTS = 48

    /**
     * The number of points that exist in the railway installation.
     */
    public static val NUM_OF_POINTS = 30

    /**
     * The number of lights that exist in the railway installation.
     */
    public static val NUM_OF_LIGHTS = 24
    
    static val speedValues = new HashMap<String, Integer>()

    /**
     * Helper variable to count region IDs
     */
    static var nextRegionID = 0;

    /**
     * Helper variable to count state IDs
     */
    static var nextStateID = 0;

    /**************************************************************************
     * T R A N S F O R M A T I O N S ******************************************
     **************************************************************************/
     
    /**
     * Transforms an instance of the RailSL metamodel to an instance of the SCCharts metamodel.
     */
    def State railSLtoSCChart(RailProgram model) {
        return generateSCChart(model.block)
    }

    /**
     * Transforms the model into an SCCharts model
     */
    def State generateSCChart(Block block) {

        var chart = createState
        // TODO: maybe rename this if Daniel finally adds chart renaming in KiCoOO
        chart.name = "Interface"
        // I N T E R F A C E
        // input int contacts[48][2][2];
        val contactsDecl = createIntDeclaration
        contactsDecl.input = true;
        val contacts = createValuedObject("contacts")
        contacts.cardinalities.add(createIntValue(NUM_OF_SEGMENTS))
        contacts.cardinalities.add(createIntValue(2))
        contacts.cardinalities.add(createIntValue(2))
        contactsDecl.attach(contacts)
        contactsDecl.annotations.add(createStringAnnotation("Wrapper", "contacts"));

        chart.declarations.add(contactsDecl)
        valObjects.put("contacts", contacts)
        
        speedValues.put("stop", 0)
        speedValues.put("slow", SPEED_SLOW)
        speedValues.put("full", SPEED_FULL)        

        // output int trackspeeds[48];
        val tracksDecl = createIntDeclaration
        tracksDecl.output = true;
        val trackSpeeds = createValuedObject("trackSpeeds")
        trackSpeeds.cardinalities.add(createIntValue(NUM_OF_SEGMENTS))
        tracksDecl.attach(trackSpeeds)
        tracksDecl.annotations.add(createStringAnnotation("Wrapper", "trackSpeeds"))

        chart.declarations.add(tracksDecl)
        valObjects.put("trackSpeeds", trackSpeeds)

        // output bool points[30];
        val pointsDecl = createBoolDeclaration
        pointsDecl.output = true
        val points = createValuedObject("points")
        points.cardinalities.add(createIntValue(NUM_OF_POINTS))
        pointsDecl.attach(points)
        pointsDecl.annotations.add(createStringAnnotation("Wrapper", "points"))

        chart.declarations.add(pointsDecl)
        valObjects.put("points", points)

        // output bool signals[48][2][3];
        val signalsDecl = createBoolDeclaration
        signalsDecl.output = true
        val signals = createValuedObject("signals")
        signals.cardinalities.add(createIntValue(NUM_OF_SEGMENTS))
        signals.cardinalities.add(createIntValue(2))
        signals.cardinalities.add(createIntValue(3))
        signalsDecl.attach(signals)
        signalsDecl.annotations.add(createStringAnnotation("Wrapper", "signals"))

        chart.declarations.add(signalsDecl)
        valObjects.put("signals", signals)

        // output bool lights[24];
        val lightsDecl = createBoolDeclaration
        lightsDecl.output = true
        val lights = createValuedObject("lights")
        lights.cardinalities.add(createIntValue(NUM_OF_LIGHTS))
        lightsDecl.attach(lights)
        lightsDecl.annotations.add(createStringAnnotation("Wrapper", "lights"))

        chart.declarations.add(lightsDecl)
        valObjects.put("lights", lights)


        // clk clock
        // annotation for the clock so that it works across regions. Not sure if we need it.
       /*val clocksUseSD = AnnotationsFactory.eINSTANCE.createTagAnnotation
        clocksUseSD.name = "ClocksUseSD"
        chart.annotations += clocksUseSD*/
        val clock = KExpressionsFactory.eINSTANCE.createValuedObject => [
            name = "clk"
        ]
        val clockDeclaration = KExpressionsFactory.eINSTANCE.createVariableDeclaration => [
            type = ValueType.CLOCK
            valuedObjects += clock
        ]
        chart.declarations.add(clockDeclaration)
        valObjects.put("clk", clock)

        // output bool closeGate
        val closeGateDecl = createBoolDeclaration
        closeGateDecl.output = true
        val closeGate = createValuedObject("closeGate")
        closeGateDecl.attach(closeGate)
        closeGateDecl.annotations.add(createStringAnnotation("Wrapper", "closeGate"))

        chart.declarations.add(closeGateDecl)
        valObjects.put("closeGate", closeGate);

        // C O N S T A N T S
        
        // track name constants
        var i = 0
        for (segment: RailSegment.values()) {
            val trackConstantDecl = createIntDeclaration
            trackConstantDecl.const = true
            val valObject = createValuedObject(segment.toString())
            valObject.initialValue = createIntValue(i)
            trackConstantDecl.attach(valObject)
            
            chart.declarations.add(trackConstantDecl)
            valObjects.put(segment.toString(), valObject)
            i++
        }
        
        // Branch / Straight
        val branchDecl = createBoolDeclaration
        branchDecl.const = true
        val branchValObject = createValuedObject("BRANCH")
        branchValObject.initialValue = createBoolValue(true)
        branchDecl.attach(branchValObject)
        
        chart.declarations.add(branchDecl)
        valObjects.put("BRANCH", branchValObject)
        
        val straightDecl = createBoolDeclaration
        straightDecl.const = true
        val straightValObject = createValuedObject("STRAIGHT")
        straightValObject.initialValue = createBoolValue(false)
        straightDecl.attach(straightValObject)
        
        chart.declarations.add(straightDecl)
        valObjects.put("STRAIGHT", straightValObject)
        
        // contacts direction
        
        val dirNoneDecl = createIntDeclaration
        dirNoneDecl.const = true
        val dirNoneValObject = createValuedObject("DIR_NONE")
        dirNoneValObject.initialValue = createIntValue(0)
        dirNoneDecl.attach(dirNoneValObject)
        
        chart.declarations.add(dirNoneDecl)
        valObjects.put("DIR_NONE", dirNoneValObject)
        
        val dirForwardDecl = createIntDeclaration
        dirForwardDecl.const = true
        val dirForwardValObject = createValuedObject("DIR_FORWARD")
        dirForwardValObject.initialValue = createIntValue(1)
        dirForwardDecl.attach(dirForwardValObject)
        
        chart.declarations.add(dirForwardDecl)
        valObjects.put("DIR_FORWARD", dirForwardValObject)
        
        val dirBackwardDecl = createIntDeclaration
        dirBackwardDecl.const = true
        val dirBackwardValObject = createValuedObject("DIR_BACKWARD")
        dirBackwardValObject.initialValue = createIntValue(2)
        dirBackwardDecl.attach(dirBackwardValObject)
        
        chart.declarations.add(dirBackwardDecl)
        valObjects.put("DIR_BACKWARD", dirBackwardValObject)
        
        val firstContactDecl = createIntDeclaration
        firstContactDecl.const = true
        val firstContactValObject = createValuedObject("firstContact")
        firstContactValObject.initialValue = createIntValue(0)
        firstContactDecl.attach(firstContactValObject)
        
        chart.declarations.add(firstContactDecl)
        valObjects.put("firstContact", firstContactValObject)
        
        val secondContactDecl = createIntDeclaration
        secondContactDecl.const = true
        val secondContactValObject = createValuedObject("secondContact")
        secondContactValObject.initialValue = createIntValue(1)
        secondContactDecl.attach(secondContactValObject)
        
        chart.declarations.add(secondContactDecl)
        valObjects.put("secondContact", secondContactValObject)
        
        val dirUnkownDecl = createIntDeclaration
        dirUnkownDecl.const = true
        val dirUnkownValObject = createValuedObject("DIR_UNKOWN")
        dirUnkownValObject.initialValue = createIntValue(3)
        dirUnkownDecl.attach(dirUnkownValObject)
        
        chart.declarations.add(dirUnkownDecl)
        valObjects.put("DIR_UNKOWN", dirUnkownValObject)
        
        // mute bell
        // output bool muteBell
        val muteBellDecl = createBoolDeclaration
        muteBellDecl.output = true
        val muteBellValObject = createValuedObject("muteBell")
        muteBellValObject.initialValue = createBoolValue(false)
        muteBellDecl.attach(muteBellValObject)
        
        chart.declarations.add(muteBellDecl)
        valObjects.put("muteBell", muteBellValObject)
    
        // A C T U A L   D I A G R A M   S Y N T H E S I S
        nextStateID = 0
        block.compile(chart)

        return chart;
    }

    /**
     * Compiles a block into a region in the given state.
     * <p>
     * Blocks are represented by purely sequential regions within the same superstate.
     * Each statement is translated to a state within the region along with an initial and a
     * final state. All statements are connected by termination transitions.
     * <p>
     * After each statement, one tick passes with no actions taken.
     */
    def Region compile(Block block, State chart) {

        var region = chart.createControlflowRegion("Thread_" + getRegionID)
        var currentState = region.createInitialState("init")

        // For each statement, create a state representing the behavior of the statement
        for (statement : block.statements) {
            var state = statement.compile(region)
            if (currentState != region.initialState) {
                // Add tick boundary
                var termTransition = currentState.createTransitionTo(state)
                termTransition.setTypeTermination
            } else {
                // Add immediate transition from initial state to next state
                var transition = currentState.createTransitionTo(state)
                transition.setImmediate
            }

            currentState = state
        }

        if (block.end.equals(BlockEnd.END)) {
            // Create final state
            val done = region.createFinalState("done")
            currentState.createImmediateTransitionTo(done).setTypeTermination
        } else {
            // Loop back to initial state
            // TODO this should work, but currently doesn't
//            var loopbackTransition = currentState.createTransitionTo(region.initialState)
//            loopbackTransition.setTypeTermination
//            loopbackTransition.delay = DelayType.DELAYED

            // Temporary fix
            val helperState = region.createState("");
            currentState.createTransitionTo(helperState).setTypeTermination
            helperState.createTransitionTo(region.initialState).setNotImmediate
        }
        
        return region
    }

    /**
     * Generates a state representing a statement.
     * 
     * The state will be located within the region passed as an argument.
     * The state will in itself contain various simple states.
     */
    def State compile(Statement statement, ControlflowRegion region) {

        var state = region.createState("");

        if (statement instanceof TimeWaitStatement) {
            state.makeTimeWaitStatement(statement as TimeWaitStatement)
        } else if (statement instanceof ContactWaitStatement) {
            state.makeContactWaitStatement(statement as ContactWaitStatement)
        } else if (statement instanceof TrackStatement) {
            state.makeTrackStatement(statement as TrackStatement)
        } else if (statement instanceof PointStatement) {
            state.makePointStatement(statement as PointStatement)
        } else if (statement instanceof LightStatement) {
            state.makeLightStatement(statement as LightStatement)
        } else if (statement instanceof ConditionalStatement) {
            state.makeConditionalStatement(statement as ConditionalStatement)
        } else if (statement instanceof ParallelStatement) {
            state.makeParallelStatement(statement as ParallelStatement)  
        } else if (statement instanceof CrossingStatement) {
            state.makeCrossingStatement(statement as CrossingStatement)
        } else if (statement instanceof Block) {
            compile(statement as Block, state)
        } else {
            throw new IllegalArgumentException("Statement needs to be one of the legal options, but is " + statement)
        }

        return state
    }

    def void makeCrossingStatement(State state, CrossingStatement cStatement) {
        state.label = "_" + getStateID() + "_Crossing"
        state.name = state.label
        val region = state.createControlflowRegion(cStatement.mode + "_crossing")
        var init = region.createInitialState("init")
        var done = region.createFinalState("done")
        var transition = init.createImmediateTransitionTo(done)

        // Fetch variable closeGate from root SCChart
        val crossing = valObjects.get("closeGate")

        transition.addEffect(
            crossing.createAssignment(createBoolValue(cStatement.parseCrossingSetting))
        )
    }

    /**
     * Transforms an empty state into a ConditionalStatement.
     * 
     * Each line is represented by its own state with internal behavior.
     */
    def void makeConditionalStatement(State state, ConditionalStatement cStatement) {
        state.label = "_" + getStateID() + "_Conditional"
        state.name = state.label
        var i = 0;

        // Fetch variable contacts from root SCChart
        val contacts = valObjects.get("contacts")
        var expressions = new ArrayList<Expression>()

        val region = state.createControlflowRegion("")
        region.createInitialState("init")
        region.createFinalState("done")

        // create trigger expressions for each statement
        for (line : cStatement.lines) {
            expressions.add(contacts.reference => [
                    indices += valObjects.get(line.segment.toString()).reference
                    indices += valObjects.get(line.contact + "Contact").reference
                    indices += createIntValue(1)
                ])
            i++
        }

        // create states for each line and connect them accordingly
        var j = 0
        for (line : cStatement.lines) {
            var currentState = region.createState("Alternative_" + j)
            line.block.compile(currentState)
            val trans = region.initialState.createImmediateTransitionTo(currentState)
            trans.trigger = expressions.get(j)
            trans.specificPriority = j + 1
            val termTrans = currentState.createTransitionTo(region.allFinalStates.head)
            termTrans.setTypeTermination
            termTrans.setNotImmediate
            j++
        }
    }

    /**
     * Transforms an empty state into a light statement state.
     * 
     * This state sets one or multiple lights to a certain setting.
     */
    def void makeLightStatement(State state, LightStatement lStatement) {
        state.label = "_" + getStateID() + "_Light"
        state.name = state.label

        val region = state.createControlflowRegion("Set_lights")
        var currentState = region.createInitialState("init")
        var i = 0

        // Fetch variable lights from root SCChart
        val lights = valObjects.get("lights")

        // Create a state for each light to be set and connect them with immediate transitions
        // Each transition will trigger one field of the array to be set
        for (light : lStatement.lights) {
            var nextState = region.createState("_S" + i)
            var transition = currentState.createImmediateTransitionTo(nextState)
            transition.addEffect(lights.createAssignment(createBoolValue(lStatement.state.literal == "on" ? true : false)) => [
                indices += createIntValue(light)
            ])
            currentState = nextState
            i++
        }
        currentState.final = true

    }

    /**
     * Transforms an empty state into a point statement state.
     * 
     * This state sets one or multiple points to a certain setting.
     */
    def void makePointStatement(State state, PointStatement spStatement) {
        state.label = "_" + getStateID() + "_SetPoint"
        state.name = state.label
        val region = state.createControlflowRegion("Set_points")
        var currentState = region.createInitialState("init")
        var i = 0

        // Fetch variable points from root SCChart
        val points = valObjects.get("points")

        // Create a state for each segment to be set and connect them with immediate transitions
        // Each transition will trigger one row of the array to be set
        for (point : spStatement.points) {
            var nextState = region.createState("_S" + i)
            var transition = currentState.createImmediateTransitionTo(nextState)
            transition.addEffect(points.createAssignment(valObjects.get(spStatement.orientation.toString().toUpperCase()).reference) => [
                indices += createIntValue(point)
            ])
            currentState = nextState
            i++
        }
        currentState.final = true
    }

    /**
     * Transforms an empty state into a track statement state.
     * 
     * This state sets one or multiple tracks to a certain setting.
     * It will also update their signals accordingly.
     */
    def void makeTrackStatement(State state, TrackStatement stStatement) {
        state.label = "_" + getStateID() + "_SetTrack"
        state.name = state.label
        
        val region = state.createControlflowRegion("Set_tracks")
        
        var speedString = ""
        var signalString = ""
        switch (stStatement.speed) {
        	case FULL: {
                speedString = "full"
                signalString = "green"
        	}
            case SLOW: {
                speedString = "slow"
                signalString = "yellow"
            }
        	default: {
                speedString = "stop"
                signalString = "red"
        	}
        }
        val direction = parseDirection(stStatement)
        var currentState = region.createInitialState("init")
        var i = 0

        // Fetch variables tracks and signals from root SCChart
        val tracks = valObjects.get("trackSpeeds")
        val signals = valObjects.get("signals")

        // Create a state for each segment to be set and connect them with immediate transitions
        // Each transition will trigger one field of each of the arrays to be set
        for (segment : stStatement.segments) {
            var nextState = region.createState("_S" + i)
            var transition = currentState.createImmediateTransitionTo(nextState)
            // Set the track speed and direction
            transition.addEffect(tracks.createAssignment(createIntValue((direction == 1 ? 1 : -1) * speedValues.get(speedString))) => [
                indices += valObjects.get(segment.toString()).reference
            ])

            currentState = nextState
            i++
        }
        currentState.final = true
    }

    /**
     * Transforms an empty state into a contact wait statement state.
     * 
     * This state will terminate once a certain contact event has occured.
     */
    def void makeContactWaitStatement(State state, ContactWaitStatement cwStatement) {
        state.label = "_" + getStateID() + "_ContactWait"
        state.name = state.label
        
        // Parse information from statement object 
        val contactIndex = cwStatement.parseContactIndex
        val modCounter = (if(cwStatement.event.equals(ContactEvent.REACH)) 1 else 0)
        
        // Fetch variable contacts from root SCChart
        val contacts = valObjects.get("contacts")
        
        // contacts[track][first|second][count]
        val contactCountExp = contacts.reference => [
            indices += valObjects.get(cwStatement.segment.toString()).reference
            indices += valObjects.get(cwStatement.contact + "Contact").reference
            indices += createIntValue(1)
        ]
        
        val contactCountExp2 = contacts.reference => [
            indices += valObjects.get(cwStatement.segment.toString()).reference
            indices += valObjects.get(cwStatement.contact + "Contact").reference
            indices += createIntValue(1)
        ]
        
        val contactCountExp3 = contacts.reference => [
            indices += valObjects.get(cwStatement.segment.toString()).reference
            indices += valObjects.get(cwStatement.contact + "Contact").reference
            indices += createIntValue(1)
        ]
       
        // contactChange = contacts[track][first|second][count] != pre(contacts[track][first|second][count])
        val contactChangeExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.NE
            subExpressions += contactCountExp
            subExpressions += createPreExpression(contactCountExp2)
        ]
        
        // contactMod = contacts[track][first|second][count] % 2
        val contactModExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.MOD
            subExpressions += contactCountExp3
            subExpressions += createIntValue(2)
        ]
        
        // contactModEQ = contactMod == modCounter
        val contactModEQExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.EQ
            subExpressions += contactModExp
            subExpressions += createIntValue(modCounter)
        ]
        
        // contactTrigger = contactChange && contactModEQ
        val contactTriggerExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.LOGICAL_AND
            subExpressions += contactChangeExp
            subExpressions += contactModEQExp
        ]

        // Create all required states
        var region = state.createControlflowRegion(cwStatement.event + "_contact_" + contactIndex + "_" + 
            cwStatement.segment);
        var init = region.createInitialState("init")
        var done = region.createFinalState("done");
        var transition = init.createImmediateTransitionTo(done)
        
        /*
         cont = contacts[track][first|second][count]
         cont != pre(cont) && (cont % 2) == modCounter
         */
        transition.trigger = contactTriggerExp
    }

    /**
     * Transforms an empty state into a time wait statement state.
     * 
     * This state will terminate once a certain amount of time has passed.
     */
    def void makeTimeWaitStatement(State state, TimeWaitStatement twStatement) {
        state.label = "_" + getStateID + "_TimeWait"
        state.name = state.label
        
        var region = state.createControlflowRegion("Wait_" + twStatement.time)
        var init = region.createInitialState("init")
        var done = region.createFinalState("done")
        
        val clock = KExpressionsFactory.eINSTANCE.createValuedObject => [
            name = "clk"
        ]
        
        val clockDeclaration = KExpressionsFactory.eINSTANCE.createVariableDeclaration => [
            type = ValueType.CLOCK
            valuedObjects += clock
        ]
        region.declarations.add(clockDeclaration)
        
        val waitExpression = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.GEQ
            subExpressions += clock.reference
            subExpressions += KExpressionsFactory.eINSTANCE.createIntValue => [
                value = twStatement.time * 1000
            ]
        ] 
        
        var transition = init.createTransitionTo(done)
        transition.trigger = waitExpression
    }
    
    /**
     * Transforms an empty state into a parallel statement state.
     */
    def void makeParallelStatement(State state, ParallelStatement pStatement) {
        state.label = "_" + getStateID + "_Parallel"
        state.name = state.label
        val sdd = createScheduleDeclaration => [ declaration |
            for (block : pStatement.blocks) {
                declaration.priorities.add(PriorityProtocol.CONFLUENT)
            }
        ]
        state.declarations += sdd
        val sd = createValuedObject(state.name)
        sdd.valuedObjects += sd
        
        for (blockIdx : pStatement.blocks.indexed) {
            val region = blockIdx.value.compile(state)
            region.schedule += createScheduleReference(sd, blockIdx.key)
        }
    }

    /**
     * Helper method providing unique state IDs
     */
    def String getStateID() {
        nextStateID++;
        return "" + (nextStateID - 1)
    }

    /**
     * Helper method providing unique region IDs
     */
    def String getRegionID() {
        nextRegionID++;
        return "" + (nextRegionID - 1);
    }

}
