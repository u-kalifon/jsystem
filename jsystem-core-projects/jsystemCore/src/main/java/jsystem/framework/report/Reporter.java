/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.framework.report;

import java.io.IOException;

import jsystem.framework.system.SystemObjectImpl;
import junit.framework.SystemTestCase;

/**
 * The Reporter is use to get the reports from the tests or APIs and send them
 * to the TestReporter(s).
 * <p>
 * An instance of the <code>Reporter</code> implementation can be found in 
 * <code>SystemTestCase</code> to be used by the test, or in <code>SystemObjectImpl</code>
 * to be used by the system object. 
 * 
 * @see SystemTestCase
 * @see SystemObjectImpl
 * @author Guy Arieli
 */
public interface Reporter extends InteractiveReporter{

	// DEPRECATED consts, which are still used in some places in the code
	public static final int PASS = 0;
	public static final int FAIL = 1;
	public static final int WARNING = 2;

	public enum ReportAttribute{
		NONE, BOLD, LINK, HTML, STEP;
	}
	
	public enum ReportStatus{
		REGULAR, PASS, WARNING, FAIL;
	}

	/**
	 * Post a test report
	 * 
	 * @param title
	 *            Report title.
	 * @param message
	 *            Report message.
	 * @param status
	 *            report status.
	 * @param attribute
	 *            report attribute.
	 */
	void report(String title, String message, ReportStatus status, ReportAttribute attribute);

	/**
	 * Post a test report
	 * 
	 * @param title
	 *            Report title.
	 * @param message
	 *            Report message.
	 * @param status
	 *            report status.
	 */
	void report(String title, String message, ReportStatus status);
	
	/**
	 * 
	 * @param title - Report title
	 * @param message - Report message
	 * @param attribute - Can hold one of the following values: REGULAR, BOLD, LINK, HTML
	 */
	void report(String title, String message, ReportAttribute attribute);

	/**
	 * Post a test report
	 * 
	 * @param title
	 *            Report title.
	 * @param status
	 *            report status.
	 */
	void report(String title, ReportStatus status);
	
	/**
	 * 
	 * @param title - Report title
	 * @param attribute - Can hold one of the following values: REGULAR, BOLD, LINK, HTML
	 */
	public void report(String title, ReportAttribute attribute);

	/**
	 * Post a test report
	 * 
	 * @param title
	 *            Report title.
	 */
	void report(String title);

	/**
	 * Post a test report
	 * 
	 * @param title
	 *            Report title.
	 * @param message
	 *            Report message.
	 */
	void report(String title, String message);

	/**
	 * Post a BOLD step report<br>
	 * <B>Note: The step report is a special report that is used later on 
	 *          for publishing to DB and Managerial analysis.<br>
	 *          use it only for Actual test steps.<br>
	 *          for regular bold messages use: <I>report.report("Your title",ReportAttribute.BOLD);</I></B>
	 * 
	 * @param stepDescription
	 *            Step description.
	 */
	void step(String stepDescription);

	/**
	 * Post a test failure report.
	 * 
	 * @param title
	 *            Test title.
	 * @param t
	 *            The exception that cause the report.
	 */
	void report(String title, Throwable t);

	/**
	 * Add link
	 * 
	 * @param title
	 *            the name (title) of the link
	 * @param link
	 *            the link url
	 */
	public void addLink(String title, String link);

	/**
	 * Save file into the reporter (every reporter implementation will handle it
	 * differently).
	 * 
	 * @param fileName
	 *            the file name.
	 * @param content
	 *            the content of the file.
	 */
	public void saveFile(String fileName, byte[] content);

	/**
	 * Set an XML test export data (will be used by the reporting application).
	 * 
	 * @param data
	 *            the XML data.
	 */
	public void setData(String data);
	
	/**
	 * start new level in the current level
	 * 
	 * @param level
	 *            level name
	 * @throws IOException
	 */
	public void startLevel(String level) throws IOException;

	/**
	 * Close current level and go back to previous level
	 * 
	 * @throws IOException
	 */
	public void stopLevel() throws IOException;
	
	/**
	 * Close all opened levels and return to Main Level
	 * 
	 * @throws IOException
	 */
	public void closeAllLevels() throws IOException;

	/**
	 * Start an internal test. An internal test is a test that is defined by the
	 * main test. It will be viewed by the reporting system as an indipendent
	 * test.
	 * 
	 * @param methodName
	 *            The internal test method name to be used
	 * @param parameters
	 *            The parameters of the internal test (spaced delimiter list) or
	 *            null if no parameters avilable.
	 * 
	 */
	public void startReport(String methodName, String parameters);

	/**
	 * Start an internal test. An internal test is a test that is defined by the
	 * main test. It will be viewed by the reporting system as an indipendent
	 * test.
	 * 
	 * @param methodName
	 *            The internal test method name to be used
	 * @param parameters
	 *            The parameters of the internal test (spaced delimiter list) or
	 *            null if no parameters available.
	 * @param classDoc
	 *            The class documentation of the internal test as should be
	 *            viewed in the reports.
	 * @param testDoc
	 *            The test documentation of the internal test as should be
	 *            viewed in the reports.
	 */
	public void startReport(String methodName, String parameters,
			String classDoc, String testDoc);

	/**
	 * End the internal test.
	 * 
	 */
	public void endReport();

	/**
	 * End the internal test
	 * 
	 * @param steps
	 *            the steps of the test as should be seen in the reporting
	 *            system.
	 * @param failCause
	 *            the fail cause of the internal test as should be seen in the
	 *            reporting system.
	 */
	public void endReport(String steps, String failCause);

	/**
	 * 
	 * @return true if the fail to pass flag is turn on.
	 */
	public boolean isFailToPass();

	/**
	 * Set the fail to pass status flag. If set to true all the reports that
	 * marked as fail or warning will be change to pass.
	 * 
	 * @param failToPass
	 *            the fail to pass status
	 */
	public void setFailToPass(boolean failToPass);

	/**
	 * 
	 * @return true if the fail to warning flag is turn on.
	 */
	public boolean isFailToWarning();

	/**
	 * Set the fail to warning status flag. If set to true all the reports that
	 * marked as fail will be change to warning.
	 * 
	 * @param failToWarning
	 *            the fail to warning status
	 */
	public void setFailToWarning(boolean failToWarning);

	/**
	 * Get the current test folder. For example for the first test it will be
	 * /log/current/test1 It should be used for file attachment to the current
	 * test log.
	 * 
	 * @return the current directory from the user.dir
	 */
	public String getCurrentTestFolder();

	/**
	 * add a property. The properties can be seen in the reporting system
	 * 
	 * @param key
	 *            the property key
	 * @param value
	 *            the property value
	 */
	public void addProperty(String key, String value);

	/**
	 * Associates a property - value with a container in the scenario hierarchy tree.
	 * Property later can be viewed in the HTML reporter later.
	 * 
	 * @param ancestorLevel - the level of test's ancestor in to which property will be associated.
	 *                        if the value is 0, the property will be associated with test's parent (either a scenario or a flow control)
	 *                        if the value is 1 , the property will be associated with test grandparent etc'.
	 *                        If the value supplied is greater then the number of levels in the scenario tree, property will
	 *                        be associated with root scenario. 
	 *                   
	 * @param key  - property key
	 * @param value - property value
	 */
	public void setContainerProperties(int ancestorLevel,String key,String value);
}
