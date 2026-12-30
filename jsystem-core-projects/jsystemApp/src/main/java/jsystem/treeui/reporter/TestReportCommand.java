/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.treeui.reporter;

import jsystem.framework.report.Reporter.ReportStatus;

/**
 */
public class TestReportCommand {

	public String command;

	public ReportStatus status;

	public boolean bold = false;

	public TestReportCommand(String command, ReportStatus status) {

		this.command = command;
		this.status = status;
	}
}
