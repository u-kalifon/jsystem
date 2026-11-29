/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.framework.report;

import jsystem.framework.report.Reporter.ReportAttribute;
import jsystem.framework.report.Reporter.ReportStatus;

/**
 * Print the reporting to the standard output.
 * 
 * @author Guy Arieli
 */
public class SystemOutTestReporter implements TestReporter {
	@Override 
	public void report(String title, String message, ReportStatus reportStatus, ReportAttribute ignore) {
		if (reportStatus == ReportStatus.PASS || reportStatus == ReportStatus.REGULAR) {
			System.out.println("\n" + title);
		} else {
			System.err.println("\n" + title);
		}
	}

	public String getName() {
		return "SystemOutTestReporter";
	}

	public void init() {

	}
}
