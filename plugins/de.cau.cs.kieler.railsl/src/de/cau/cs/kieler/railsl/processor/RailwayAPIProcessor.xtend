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
package de.cau.cs.kieler.railsl.processor

import de.cau.cs.kieler.core.properties.IProperty
import de.cau.cs.kieler.core.properties.Property
import de.cau.cs.kieler.kicool.compilation.ExecutableContainer
import de.cau.cs.kieler.kicool.deploy.ProjectInfrastructure
import de.cau.cs.kieler.kicool.deploy.processor.AbstractSystemCompilerProcessor
import java.io.File
import de.cau.cs.kieler.kicool.compilation.CodeContainer

/**
 * @author als
 *
 */
class RailwayAPIProcessor extends AbstractSystemCompilerProcessor<CodeContainer, ExecutableContainer> {
    
    public static val IProperty<String> FOLDER = 
        new Property<String>("de.cau.cs.kieler.railsl.railway.api.dir", "interface")
        
    public static val IProperty<String> CONTROLLER = 
        new Property<String>("de.cau.cs.kieler.railsl.compile.controller", "controller.json")
    
    override getId() {
        return "de.cau.cs.kieler.railsl.railway.api"
    }
    
    override getName() {
        return "Compile Railway API"
    }
    
    override process() {
        
        val infra = ProjectInfrastructure.getProjectInfrastructure(environment)
        val base = infra.generatedCodeFolder
        val api = new File(base, environment.getProperty(FOLDER))
        
        logger.println
        logger.println("== Build API ==")
        
        val compileChartCommand = newArrayList("bash")
        compileChartCommand += "compile_json.sh"
        val jsonFile = new File(base, environment.getProperty(CONTROLLER))
        compileChartCommand += jsonFile.getPath
        
        logger.println("compiling " + jsonFile.getPath)
        
        // Run compile_json.sh
        val jsonSuccess = compileChartCommand.invoke(api)?:-1 == 0
        if (!jsonSuccess) {
            environment.errors.add("running compile_json.sh was not successful (exit value != 0)")
            logger.println("Compilation failed")
        }
        
        val compileInterfaceCommand = newArrayList("mvn")
        compileInterfaceCommand += "install"
        
        // Run mvn compile
        logger.println("running mvn install")
        val compileSuccess = compileChartCommand.invoke(api)?:-1 == 0
        if (!compileSuccess) {
            environment.errors.add("mvn install was not successful (exit value != 0)")
            logger.println("Compilation failed")
        }
        
        val buf = logger.closeLog("railsl-api.log").snapshot
        logger.saveIntermediateLog(environment, "railsl-api.log")
        
    }
    
}
