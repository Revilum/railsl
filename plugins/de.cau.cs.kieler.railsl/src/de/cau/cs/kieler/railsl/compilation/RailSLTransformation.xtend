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
import de.cau.cs.kieler.kexpressions.KExpressionsFactory
import de.cau.cs.kieler.kexpressions.OperatorType
import de.cau.cs.kieler.kexpressions.PriorityProtocol
import de.cau.cs.kieler.kexpressions.ValueType
import de.cau.cs.kieler.kexpressions.ValuedObject
import de.cau.cs.kieler.kexpressions.ValuedObjectReference
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsCreateExtensions
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsDeclarationExtensions
import de.cau.cs.kieler.kexpressions.extensions.KExpressionsValuedObjectExtensions
import de.cau.cs.kieler.kexpressions.keffects.KEffectsFactory
import de.cau.cs.kieler.kexpressions.keffects.extensions.KEffectsExtensions
import de.cau.cs.kieler.kicool.compilation.Processor
import de.cau.cs.kieler.kicool.compilation.ProcessorType
import de.cau.cs.kieler.kicool.kitt.tracing.Traceable
import de.cau.cs.kieler.railsl.railSL.BellStatement
import de.cau.cs.kieler.railsl.railSL.Block
import de.cau.cs.kieler.railsl.railSL.ConditionalEnd
import de.cau.cs.kieler.railsl.railSL.ConditionalLine
import de.cau.cs.kieler.railsl.railSL.ConditionalStatement
import de.cau.cs.kieler.railsl.railSL.ContactConditionalLine
import de.cau.cs.kieler.railsl.railSL.ContactEvent
import de.cau.cs.kieler.railsl.railSL.ContactWaitStatement
import de.cau.cs.kieler.railsl.railSL.CrossingStatement
import de.cau.cs.kieler.railsl.railSL.LightStatement
import de.cau.cs.kieler.railsl.railSL.LineStatement
import de.cau.cs.kieler.railsl.railSL.MuteOP
import de.cau.cs.kieler.railsl.railSL.ParallelStatement
import de.cau.cs.kieler.railsl.railSL.PointStatement
import de.cau.cs.kieler.railsl.railSL.RailLine
import de.cau.cs.kieler.railsl.railSL.RailProgram
import de.cau.cs.kieler.railsl.railSL.RailSegment
import de.cau.cs.kieler.railsl.railSL.Statement
import de.cau.cs.kieler.railsl.railSL.TimeConditionalLine
import de.cau.cs.kieler.railsl.railSL.TimeWaitStatement
import de.cau.cs.kieler.railsl.railSL.TrackStatement
import de.cau.cs.kieler.sccharts.ControlflowRegion
import de.cau.cs.kieler.sccharts.DelayType
import de.cau.cs.kieler.sccharts.SCCharts
import de.cau.cs.kieler.sccharts.SCChartsFactory
import de.cau.cs.kieler.sccharts.State
import de.cau.cs.kieler.sccharts.extensions.SCChartsActionExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsControlflowRegionExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsStateExtensions
import de.cau.cs.kieler.sccharts.extensions.SCChartsTransitionExtensions
import java.util.HashMap
import org.eclipse.emf.ecore.util.EcoreUtil
import de.cau.cs.kieler.railsl.railSL.TrackSpeed
import de.cau.cs.kieler.railsl.railSL.CrossingMode
import de.cau.cs.kieler.kexpressions.VariableDeclaration

/**
 * Transforms a RailSL model to an SCChart.
 * 
 * @author Philip Eumann (peu) - stu121235@mail.uni-kiel.de
 * @author Nils Jacobs (nja) - stu235273@mail.uni-kiel.de
 * @author Tokessa Hamann (toh) - stu235245@mail.uni-kiel.de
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
    public static val SPEED_SLOW = 90;

    /**
     * The speed value for full speed driving
     */
    public static val SPEED_FULL = 240;

    /**
     * Maps variable names in the top-level SCChart to their corresponding @code{ValuedObjects}.
     */
    static val valObjects = new HashMap<String, ValuedObject>()
    
    static val lineTrackMap = new HashMap<RailLine, RailSegment[]>()
    
    public static val NUM_GATES = 2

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
    
    def VariableDeclaration createStartContactCountDecl() {
         val startContactDecl = createIntDeclaration
        val startContactCountObject = createValuedObject("startContactCount")
        startContactDecl.attach(startContactCountObject)
        
        return startContactDecl
    }
    
    def VariableDeclaration createClock() {
        val clock = KExpressionsFactory.eINSTANCE.createValuedObject => [
            name = "clk"
        ]
        val clockDeclaration = KExpressionsFactory.eINSTANCE.createVariableDeclaration => [
            type = ValueType.CLOCK
            valuedObjects += clock
        ]
        
        return clockDeclaration
    }

    /**
     * Transforms the model into an SCCharts model
     */
    def State generateSCChart(Block block) {

        var chart = createState
        chart.name = "Controller"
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
        val clock = KExpressionsFactory.eINSTANCE.createValuedObject => [
            name = "clk"
        ]
        val clockDeclaration = KExpressionsFactory.eINSTANCE.createVariableDeclaration => [
            type = ValueType.CLOCK
            valuedObjects += clock
        ]
        chart.declarations.add(clockDeclaration)
        valObjects.put("clock", clock)

        // output bool closeGates[2]
        val closeGateDecl = createBoolDeclaration
        closeGateDecl.output = true
        val closeGates = createValuedObject("closeGates")
        closeGates.cardinalities.add(createIntValue(NUM_GATES))
        closeGateDecl.attach(closeGates)
        closeGateDecl.annotations.add(createStringAnnotation("Wrapper", "closeGates"))
        
        chart.declarations.add(closeGateDecl)
        valObjects.put("closeGates", closeGates);
        
        // output bool ringBell
        val ringBellDecl = createBoolDeclaration
        ringBellDecl.output = true
        val ringBell = createValuedObject("ringBell")
        ringBellDecl.attach(ringBell)
        ringBellDecl.annotations.add(createStringAnnotation("Wrapper", "ringBell"))

        chart.declarations.add(ringBellDecl)
        valObjects.put("ringBell", ringBell);

        // C O N S T A N T S
        val KH_STTracks = #[RailSegment.KH_ST_0, RailSegment.KH_ST_6]
        val KH_LNTracks = #[RailSegment.KH_LN_0, RailSegment.KH_LN_1, RailSegment.KH_LN_2, RailSegment.KH_LN_3, RailSegment.KH_LN_4, RailSegment.KH_LN_4, RailSegment.KH_LN_6, RailSegment.KH_LN_7, RailSegment.KH_LN_8]
        val OC_STTracks = #[RailSegment.OC_ST_0, RailSegment.OC_ST_4]
        val OC_LNTracks = #[RailSegment.OC_LN_0, RailSegment.OC_LN_1, RailSegment.OC_LN_2, RailSegment.OC_LN_3, RailSegment.OC_LN_4, RailSegment.OC_LN_5, RailSegment.OC_JCT_0]
        val IC_STTracks = #[RailSegment.IC_ST_0, RailSegment.IC_ST_4]
        val IC_LNTracks = #[RailSegment.IC_LN_0, RailSegment.IC_LN_1, RailSegment.IC_LN_2, RailSegment.IC_LN_3, RailSegment.IC_LN_4, RailSegment.IC_LN_5, RailSegment.IC_JCT_0]
        val IO_Tracks = #[RailSegment.IO_LN_0, RailSegment.IO_LN_1, RailSegment.IO_LN_2]
        val OI_Tracks = #[RailSegment.OI_LN_0, RailSegment.OI_LN_1, RailSegment.OI_LN_2]
        
        val KHTracks = KH_STTracks + KH_LNTracks
        val OCTracks = OC_STTracks + OC_LNTracks
        val ICTracks = IC_STTracks + IC_LNTracks
        
        lineTrackMap.put(RailLine.KH, KHTracks)
        lineTrackMap.put(RailLine.KH_LN, KH_LNTracks)
        lineTrackMap.put(RailLine.OC, OCTracks)
        lineTrackMap.put(RailLine.OC_LN, OC_LNTracks)
        lineTrackMap.put(RailLine.IC, ICTracks)
        lineTrackMap.put(RailLine.IC_LN, IC_LNTracks)
        lineTrackMap.put(RailLine.IO, IO_Tracks)
        lineTrackMap.put(RailLine.OI, OI_Tracks)
        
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
        
        val firstContactDecl = createIntDeclaration
        firstContactDecl.const = true
        val firstContactValObject = createValuedObject("firstCont")
        firstContactValObject.initialValue = createIntValue(0)
        firstContactDecl.attach(firstContactValObject)
        
        chart.declarations.add(firstContactDecl)
        valObjects.put("firstCont", firstContactValObject)
        
        val secondContactDecl = createIntDeclaration
        secondContactDecl.const = true
        val secondContactValObject = createValuedObject("secondCont")
        secondContactValObject.initialValue = createIntValue(1)
        secondContactDecl.attach(secondContactValObject)
        
        chart.declarations.add(secondContactDecl)
        valObjects.put("secondCont", secondContactValObject)
        
        // mute bell
        // output bool muteBell
        val muteBellDecl = createBoolDeclaration
        muteBellDecl.output = true
        val muteBellValObject = createValuedObject("muteBell")
        muteBellValObject.initialValue = createBoolValue(false)
        muteBellDecl.attach(muteBellValObject)
        
        chart.declarations.add(muteBellDecl)
        valObjects.put("muteBell", muteBellValObject)
        
        // int startContactCount
        val startContactCountDecl = createStartContactCountDecl()
        chart.declarations.add(startContactCountDecl)
        valObjects.put("startContactCount", startContactCountDecl.valuedObjects.first)
    
        // A C T U A L   D I A G R A M   S Y N T H E S I S
        nextStateID = 0
        
        val region = chart.createControlflowRegion("Controller")
        val initalState = region.createInitialState("init")
        val lastState = block.compile(region, initalState)
        if (lastState !== null) {
            lastState.setConnector(false)
            lastState.setFinal
            lastState.label = "done"
        }
        
        
        return chart;
    }
    
    // creates region that waits until the specified contact is reached/passed
    def Expression createContactWaitExpression(boolean reach, ValuedObjectReference contact, ValuedObjectReference startCount) {
        val modCounter = reach ? 1 : 0
        
        // contactChange = contacts[track][first|second][count] != startContactValue
        val contactChangeExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.NE
            subExpressions += EcoreUtil.copy(contact)
            subExpressions += startCount
        ]
        
        // contactMod = contacts[track][first|second][count] % 2
        val contactModExp = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.MOD
            subExpressions += EcoreUtil.copy(contact)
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
        
        return contactTriggerExp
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
    def State compile(Block block, ControlflowRegion region, State startConnector) {
        var lastState = startConnector

        // For each statement, create a state representing the behavior of the statement
        for (statement : block.statements) {
            val newState = statement.compile(region, lastState)

            lastState = newState
        }
        
        return lastState
    }
    
    def State compile(ConditionalLine condLine, ControlflowRegion region, State startConnector) {
        var lastState = startConnector

        // For each statement, create a state representing the behavior of the statement
        for (statement : condLine.statements) {
            val newState = statement.compile(region, lastState)

            lastState = newState
        }
        
        return lastState
    }

    /**
     * Generates a state representing a statement.
     * 
     * The state will be located within the region passed as an argument.
     * The state will in itself contain various simple states.
     */
    def State compile(Statement statement, ControlflowRegion region, State lastState) {

        if (statement instanceof TimeWaitStatement) {
            return lastState.makeTimeWaitStatement(region, statement as TimeWaitStatement)
        } else if (statement instanceof ContactWaitStatement) {
            return lastState.makeContactWaitStatement(region, statement as ContactWaitStatement)
        } else if (statement instanceof TrackStatement) {
            return lastState.makeTrackStatement(region, statement as TrackStatement)
        } else if (statement instanceof LineStatement) {
            return lastState.makeLineStatement(region, statement as LineStatement)
        } else if (statement instanceof PointStatement) {
            return lastState.makePointStatement(region, statement as PointStatement)
        } else if (statement instanceof LightStatement) {
            return lastState.makeLightStatement(region, statement as LightStatement)
        } else if (statement instanceof ConditionalStatement) {
            return lastState.makeConditionalStatement(region, statement as ConditionalStatement)
        } else if (statement instanceof ParallelStatement) {
            return lastState.makeParallelStatement(region, statement as ParallelStatement)  
        } else if (statement instanceof CrossingStatement) {
            return lastState.makeCrossingStatement(region, statement as CrossingStatement)
        } else if (statement instanceof BellStatement) {
            return lastState.makeMuteBellStatemen(region, statement as BellStatement)
        } else if (statement instanceof Block) {
            return compile(statement as Block, region, lastState)
        } else {
            throw new IllegalArgumentException("Statement needs to be one of the legal options, but is " + statement)
        }
    }
    
    def State makeMuteBellStatemen(State startConnector, ControlflowRegion region, BellStatement bStatement) {
        val muteBell = valObjects.get("muteBell")
        
        val finalConnector = region.createState("_MB" + getStateID())
        finalConnector.setConnector(true)
        val transition = startConnector.createImmediateTransitionTo(finalConnector)
        transition.addEffect(
            muteBell.createAssignment(createBoolValue(bStatement.muter.equals(MuteOP.MUTE)))
        )
        
        return finalConnector
    }

    def State makeCrossingStatement(State startConnector, ControlflowRegion region, CrossingStatement cStatement) {
        var done = region.createState("_Crossing" + getStateID())
        done.setConnector(true)

        // Fetch variable closeGate from root SCChart
        val closeGates = valObjects.get("closeGates")
        val ringBell = valObjects.get("ringBell")
        
        val close = cStatement.mode.equals(CrossingMode.CLOSE)
        
        val firstGateRef = closeGates.reference => [
            indices += createIntValue(0)
        ]
        val firstGateAssignment = KEffectsFactory.eINSTANCE.createAssignment
        firstGateAssignment.reference = firstGateRef
        firstGateAssignment.expression = createBoolValue(close)
        
        val firstbufState = region.createState("_1Crossing" + getStateID())
        firstbufState.setConnector(true)
        val firstTrans = startConnector.createImmediateTransitionTo(firstbufState)
        firstTrans.addAssignment(firstGateAssignment)
        
        val secondGateRef = closeGates.reference => [
            indices += createIntValue(1)
        ]
        val secondGateAssignment = KEffectsFactory.eINSTANCE.createAssignment
        secondGateAssignment.reference = secondGateRef
        secondGateAssignment.expression = createBoolValue(close)
        
        val secondbufState = region.createState("_2Crossing" + getStateID())
        secondbufState.setConnector(true)
        val secondTrans = firstbufState.createImmediateTransitionTo(secondbufState)
        secondTrans.addAssignment(secondGateAssignment)

        val finalTrans = secondbufState.createImmediateTransitionTo(done)
        finalTrans.addEffect(
            ringBell.createAssignment(createBoolValue(close))
        )
        
        return done
    }

    /**
     * Transforms an empty state into a ConditionalStatement.
     * 
     * Each line is represented by its own state with internal behavior.
     */
    def State makeConditionalStatement(State startConnector, ControlflowRegion region, ConditionalStatement cStatement) {
        // Fetch variable contacts from root SCChart
        val contacts = valObjects.get("contacts")
        
        val regionState = startConnector
        regionState.setConnector(false)
        
        //TODO: set to initial connector
        val branchRegion = regionState.createControlflowRegion("BRANCH_" + getRegionID())
        regionState.label = "BRANCH"
        
        var lastInitConnector = branchRegion.createInitialState("init")
        val waitState = branchRegion.createState("wait")
        val doneState = branchRegion.createFinalState("done")
        
        // startContactValue state var
        val startContactsDecl = createIntDeclaration
        val startContactsCountObject = createValuedObject("startContactsCount")
        startContactsCountObject.cardinalities.add(createIntValue(cStatement.lines.length))
        startContactsDecl.attach(EcoreUtil.copy(startContactsCountObject))
        branchRegion.declarations.add(startContactsDecl)
        
        val oldStartContactDecl = valObjects.get("startContactCount")
        val oldClock = valObjects.get("clock")
                
        val startContactDecl = createStartContactCountDecl()
        branchRegion.declarations.add(startContactDecl)
        valObjects.put("startContactCount", startContactDecl.valuedObjects.first)
                
        val clockDecl = createClock()
        branchRegion.declarations.add(clockDecl)
        valObjects.put("clock", clockDecl.valuedObjects.first)
        branchRegion.declarations.add(clockDecl)
        
        // create states for each line and connect them accordingly
        var j = 0
        for (line : cStatement.lines) {
            var Expression waitExpression
            if (line.conditions instanceof ContactConditionalLine) {
                val contactCondition = line.conditions as ContactConditionalLine
                val contactRef = contacts.reference => [
                    indices += valObjects.get(contactCondition.segment.toString()).reference
                    indices += valObjects.get(contactCondition.contact + "Cont").reference
                    indices += createIntValue(1)
                ]
             
                val setCountConnector = branchRegion.createState("_SetCounter" + getStateID())
                setCountConnector.setConnector(true)
                val setTrans = lastInitConnector.createImmediateTransitionTo(setCountConnector)
                
                val i = j // lambda requires j to be immutable, so we use val
                val startContactCountRef = startContactsCountObject.reference => [
                    indices += createIntValue(i)
                ]
                
                val assignment = KEffectsFactory.eINSTANCE.createAssignment
                assignment.reference = startContactCountRef
                assignment.expression = EcoreUtil.copy(contactRef)
                setTrans.addEffect(assignment)
                
                lastInitConnector = setCountConnector
                
                waitExpression = createContactWaitExpression(true, contactRef, EcoreUtil.copy(startContactCountRef))
                
            } else if (line.conditions instanceof TimeConditionalLine) {
                val timeCondition = line.conditions as TimeConditionalLine
                
                waitExpression = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
                operator = OperatorType.GEQ
                    subExpressions += clockDecl.valuedObjects.first.reference
                    subExpressions += KExpressionsFactory.eINSTANCE.createIntValue => [
                        value = timeCondition.time * 1000
                    ]
                ]
            } else {
                throw new IllegalArgumentException("Illegal wait type " + line)
            }

            
            
                
            val alternativeConnector = branchRegion.createState("Alternative_" + j)
            alternativeConnector.setConnector(true)
            
            val altTrans = waitState.createTransitionTo(alternativeConnector)
            altTrans.trigger = waitExpression
            altTrans.specificPriority = j + 1
            
            val finalBranchConnector = line.compile(branchRegion, alternativeConnector)
            
            if (line.end.equals(ConditionalEnd.CONTINUE)) {
                val loopTransition = finalBranchConnector.createImmediateTransitionTo(waitState)
                loopTransition.addEffect(
                    clockDecl.valuedObjects.first.createAssignment(createIntValue(0))
                )
                
            } else { // DONE, meaning the branching terminates
                finalBranchConnector.createImmediateTransitionTo(doneState)
            }
            
            j++
        }
        
        lastInitConnector.createImmediateTransitionTo(waitState)
        
        val finalConnector = region.createState("done" + getStateID())
        finalConnector.setConnector(true)
        val termTrans = regionState.createTerminationTo(finalConnector)
        termTrans.setDelay(DelayType.DELAYED)
        
        valObjects.put("startContactCount", oldStartContactDecl)
        valObjects.put("clock", oldClock)
        
        return finalConnector
    }

    /**
     * Transforms an empty state into a light statement state.
     * 
     * This state sets one or multiple lights to a certain setting.
     */
    def State makeLightStatement(State startConnector, ControlflowRegion region, LightStatement lStatement) {
        // Fetch variable lights from root SCChart
        val lights = valObjects.get("lights")
        var lastConnector = startConnector
        // Create a state for each light to be set and connect them with immediate transitions
        // Each transition will trigger one field of the array to be set
        for (light : lStatement.lights) {
            val nextConnector = region.createState("_L" + getStateID())
            nextConnector.setConnector(true)
            val transition = lastConnector.createImmediateTransitionTo(nextConnector)
            transition.addEffect(lights.createAssignment(createBoolValue(lStatement.state.literal == "on" ? true : false)) => [
                indices += createIntValue(light)
            ])
            lastConnector = nextConnector
        }
        
        return lastConnector
    }

    /**
     * Transforms an empty state into a point statement state.
     * 
     * This state sets one or multiple points to a certain setting.
     */
    def State makePointStatement(State startConnector, ControlflowRegion region, PointStatement spStatement) {
        // Fetch variable points from root SCChart
        val points = valObjects.get("points")
        var lastConnector = startConnector
        // Create a state for each segment to be set and connect them with immediate transitions
        // Each transition will trigger one row of the array to be set
        for (point : spStatement.points) {
            var nextConnector = region.createState("_P" + getStateID())
            nextConnector.setConnector(true)
            var transition = lastConnector.createImmediateTransitionTo(nextConnector)
            transition.addEffect(points.createAssignment(valObjects.get(spStatement.orientation.toString().toUpperCase()).reference) => [
                indices += createIntValue(point)
            ])
            lastConnector = nextConnector
        }
        return lastConnector
    }
    
    def State buildTrackStates(State startConnector, ControlflowRegion region, RailSegment[] segments, TrackSpeed tSpeed, boolean forward) {
        var speed = 0
        switch (tSpeed) {
        	case FAST: {
                speed = SPEED_FULL
        	}
            case SLOW: {
                speed = SPEED_SLOW
            }
        	default: {
                speed = 0
        	}
        }
        
        // Fetch variables tracks and signals from root SCChart
        val tracks = valObjects.get("trackSpeeds")
        var lastConnector = startConnector
        // Create a state for each segment to be set and connect them with immediate transitions
        // Each transition will trigger one field of each of the arrays to be set
        for (segment : segments) {
            var nextConnector = region.createState("_T" + getStateID())
            nextConnector.setConnector(true)
            var transition = lastConnector.createImmediateTransitionTo(nextConnector)
            // Set the track speed and direction
            transition.addEffect(tracks.createAssignment(createIntValue((forward ? 1 : -1) * speed)) => [
                indices += valObjects.get(segment.toString()).reference
            ])

            lastConnector = nextConnector
        }
        
        return lastConnector
    }
    
    /**
     * Transforms an empty state into a track statement state.
     * 
     * This state sets one or multiple tracks to a certain setting.
     */
    def State makeTrackStatement(State startConnector, ControlflowRegion region, TrackStatement stStatement) {
        buildTrackStates(startConnector, region, stStatement.segments, stStatement.speed, !stStatement.reverse)
    }
    
    /**
     * Transforms a railline to multiple set track connectors.
     */
    def State makeLineStatement(State startConnector, ControlflowRegion region, LineStatement lineStatement) {
        var finalConnector = startConnector
        
        for (railLine : lineStatement.railLines) {
            val segments = lineTrackMap.get(railLine)
            finalConnector = buildTrackStates(finalConnector, region, segments, lineStatement.speed, !lineStatement.reverse)
            
        }
        
        return finalConnector
    }

    /**
     * Transforms an empty state into a contact wait statement state.
     * 
     * This state will terminate once a certain contact event has occurred.
     */
    def State makeContactWaitStatement(State startConnector, ControlflowRegion region, ContactWaitStatement cwStatement) {
        val startContactCount = valObjects.get("startContactCount")
        val waitForReach = cwStatement.event.equals(ContactEvent.REACH)
        
        val contacts = valObjects.get("contacts")
        
        val contactCountRef = contacts.reference => [
            indices += valObjects.get(cwStatement.segment.toString()).reference
            indices += valObjects.get(cwStatement.contact + "Cont").reference
            indices += createIntValue(1)
        ]
        
        val waitState = region.createState("_Contact_Wait_" + getStateID())
        
        val initTrans = startConnector.createImmediateTransitionTo(waitState)
        initTrans.addEffect(startContactCount.createAssignment(EcoreUtil.copy(contactCountRef)))
        
        val finalConnector = region.createState("_Wait_Done_" + getStateID())
        finalConnector.setConnector(true)
        //create delayed transition that triggers when the contact is reached/passed
        val waitTrans = waitState.createTransitionTo(finalConnector)
        waitTrans.trigger = createContactWaitExpression(waitForReach, EcoreUtil.copy(contactCountRef), EcoreUtil.copy(startContactCount.reference))

        return finalConnector
    }

    /**
     * Transforms an empty state into a time wait statement state.
     * 
     * This state will terminate once a certain amount of time has passed.
     */
    def State makeTimeWaitStatement(State startConnector, ControlflowRegion region, TimeWaitStatement twStatement) {
        val clock = valObjects.get("clock")
        val waitState = region.createState("Time_Wait_" + getStateID())
        
        val resetTrans = startConnector.createImmediateTransitionTo(waitState)
        resetTrans.addEffect(
            clock.createAssignment(createIntValue(0))
        )
        
        val finalConnector = region.createState("_TW_Done" + getStateID())
        finalConnector.setConnector(true)
        
        val waitExpression = KExpressionsFactory.eINSTANCE.createOperatorExpression => [
            operator = OperatorType.GEQ
            subExpressions += clock.reference
            subExpressions += KExpressionsFactory.eINSTANCE.createIntValue => [
                value = twStatement.time * 1000
            ]
        ]
        
        val waitTrans = waitState.createTransitionTo(finalConnector)
        waitTrans.trigger = waitExpression
        
        return finalConnector
    }
    
    /**
     * Transforms an empty state into a parallel statement state.
     */
    def State makeParallelStatement(State startConnector, ControlflowRegion region, ParallelStatement pStatement) {
        val startState = startConnector
        startState.setConnector(false)
        startState.label = "_" + getStateID + "_Parallel"
        startState.name = startState.label
        val sdd = createScheduleDeclaration => [ declaration |
            for (block : pStatement.blocks) {
                declaration.priorities.add(PriorityProtocol.CONFLUENT)
            }
        ]
        startState.declarations += sdd
        val sd = createValuedObject(startState.name)
        sdd.valuedObjects += sd
        
        for (blockIdx : pStatement.blocks.indexed) {
            val parallelRegion = startState.createControlflowRegion("_P" + getRegionID())
            
            val oldStartContactDecl = valObjects.get("startContactCount")
            val oldClock = valObjects.get("clock")
            
            val startContactDecl = createStartContactCountDecl()
            parallelRegion.declarations.add(startContactDecl)
            valObjects.put("startContactCount", startContactDecl.valuedObjects.first)
            
            val clockDecl = createClock()
            parallelRegion.declarations.add(clockDecl)
            valObjects.put("clock", clockDecl.valuedObjects.first)
            
            val initState = parallelRegion.createInitialState("init")
            
            val lastConnector = blockIdx.value.compile(parallelRegion, initState)
            if (lastConnector !== null) {
                lastConnector.setConnector(false)
                lastConnector.setFinal()
            }
            
            parallelRegion.schedule += createScheduleReference(sd, blockIdx.key)
            
            valObjects.put("startContactCount", oldStartContactDecl)
            valObjects.put("clock", oldClock)
        }
        
        val finalConnector = region.createState("_P" + getStateID())
        finalConnector.setConnector(true)
        val termTransition = startState.createTerminationTo(finalConnector)
        termTransition.setDelay(DelayType.DELAYED)
        
        return finalConnector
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
