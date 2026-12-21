/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package tests.jsystem.framework.report;

import jsystem.framework.report.Reporter.ReportAttribute;
import jsystem.framework.report.Reporter.ReportStatus;
import junit.framework.SystemTestCase;

public class InternalTestTest extends SystemTestCase {

	public void testBasic(){
		report.startReport("myInternalTest", null);
		report.report("Steps in myInternalTest", null, ReportStatus.PASS, ReportAttribute.BOLD);
		report.endReport();
		report.startReport("myInternalTest2", null);
		report.report("Steps in myInternalTest2", null, ReportStatus.PASS, ReportAttribute.BOLD);
		report.endReport();
		report.startReport("myInternalTest3", null);
		report.report("Steps in myInternalTest3", null, ReportStatus.PASS, ReportAttribute.BOLD);
		//report.report("xxx","yyy", false);
		report.endReport();
	}
}
