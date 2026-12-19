/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package com.aqua.services.fixtures;

import java.io.File;

import jsystem.framework.RunProperties;
import jsystem.framework.fixture.Fixture;
import jsystem.framework.report.Reporter.ReportAttribute;
import jsystem.runner.agent.ProjectComponent;
import jsystem.runner.projectsync.ProjectZip;

import com.aqua.services.AgentConnection;

/**
 * AgentDefaultProjectFixture Fixture
 * 
 * @author KobiG
 */

public class AgentDefaultProjectFixture extends Fixture {

	private AgentConnection agentConnection;

	public AgentDefaultProjectFixture() {
		setParentFixture(AgentFixture.class);
	}

	/**
	 * Sync environment with agent first time
	 */
	@SuppressWarnings("deprecation")
	public void setUp() throws Exception {
		report.report("Synchronize - zipping and etc.", ReportAttribute.BOLD);
		// New Local Variable
		agentConnection = (AgentConnection) system.getSystemObject("AgentConnection");
		String projectClasses = RunProperties.getInstance().getRunProperty("projectDir") + "/resources/jsystemAgentProject/classes";
		String sutFile = "AgentConnection.xml";
		String currentScenario = "scenarios/agentScenarioDefault";
		File zippedProject = null;
		// End New Local Variable
		// Zipping
		report.report("Creating zip file from " + projectClasses, ReportAttribute.BOLD);
		ProjectZip zipper = new ProjectZip(new File(projectClasses));
		zippedProject = zipper.zipProject(ProjectComponent.values());
		String projectName = ProjectZip.getProjectNameFromClassesPath(new File(projectClasses));
		report.report("Sending the project " + projectName + " in zip file", ReportAttribute.BOLD);
		agentConnection.client.synchronizeProject(zippedProject, projectName, currentScenario, sutFile, null, null);
		// End Zipping
		report.report("End of Synchronize - zipping and etc.", ReportAttribute.BOLD);
	}
}
