/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.framework.report;

import jsystem.framework.report.Reporter.ReportAttribute;
import jsystem.framework.report.Reporter.ReportStatus;

/**
 * TestReporter defines the methods that should be implemented by all system
 * reporters, and is called by Reporter when tests and APIs generate a report.
 * The reporter should register itself with the ListenerManager, and will be
 * notified by the report method when a report is added.
 * 
 * @author guy.arieli
 * 
 */
public interface TestReporter {
	/**
	 * This method will be called by the ListenerManager when new report is
	 * added.
	 * note: this method added to manage situation with warning status
	 * 
	 * @param title
	 *            the report title.
	 * @param message
	 *            the report message
	 * @param status
	 *            report status.
	 * @param attribute
	 *            report attribute.
	 */
	void report(String title, String message, ReportStatus status, ReportAttribute attribute);
	
	/**
	 * Get the reporter unique name.
	 * 
	 * @return the reporter name.
	 */
	public String getName();

	/**
	 * Init the reporter
	 * 
	 * @author guy.arieli
	 * 
	 */
	public void init();

}
