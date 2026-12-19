/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package tests.jsystem.framework.report;

import jsystem.framework.report.Reporter.ReportAttribute;
import junit.framework.SystemTestCase;

public class InternalTestTest extends SystemTestCase {

	@SuppressWarnings("deprecation")
	public void testBasic(){
		report.startReport("myInternalTest", null);
		report.report("Steps in myInternalTest", ReportAttribute.BOLD);
		report.endReport();
		report.startReport("myInternalTest2", null);
		report.report("Steps in myInternalTest2", ReportAttribute.BOLD);
		report.endReport();
		report.startReport("myInternalTest3", null);
		report.report("Steps in myInternalTest3", ReportAttribute.BOLD);
		//report.report("xxx","yyy", false);
		report.endReport();
	}
}
