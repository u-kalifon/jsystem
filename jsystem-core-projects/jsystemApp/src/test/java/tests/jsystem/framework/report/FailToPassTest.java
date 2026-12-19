/*
 * Created on 24/10/2006
 *
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package tests.jsystem.framework.report;

import jsystem.framework.report.Reporter.ReportStatus;
import junit.framework.SystemTestCase;

public class FailToPassTest extends SystemTestCase {
	public void testSetFailToPass(){
		report.setFailToPass(true);
		report.report("this report originaly failed", " ", ReportStatus.FAIL);
	}
	public void testSetFailToWarning() throws Exception{
		report.setFailToWarning(true);
		report.report("this report originaly failed", " ", ReportStatus.FAIL);
		report.report("this report originaly failed", " ", ReportStatus.FAIL);
		report.report("this report originaly failed", " ", ReportStatus.FAIL);
		throw new Exception("test fail");
		//report.report(report.getCurrentTestFolder());
	}
	public void testWarning(){
		report.report("this report originaly warn", " ",ReportStatus.WARNING);
		report.report("this report originaly warn", " ",ReportStatus.WARNING);
		
		report.report(report.getCurrentTestFolder(), ReportStatus.REGULAR);
	}
}
