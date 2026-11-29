/*
 * Created on 28/07/2006
 *
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.framework.report;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jsystem.framework.FrameworkOptions;
import jsystem.framework.JSystemProperties;
import jsystem.framework.common.CommonResources;
import jsystem.utils.FileUtils;
import jsystem.utils.StringUtils;
import junit.framework.JSystemJUnit4ClassRunner;
import junit.framework.SystemTest;
import junit.framework.Test;

public abstract class DefaultReporterImpl implements Reporter {
	
	private Logger log = LoggerFactory.getLogger(DefaultReporterImpl.class);

	protected boolean failToWarning = false;

	protected boolean failToPass = false;

	protected String date = null;

	protected Test currentTest = null;
	
	protected SystemTest systemTest;
	
	protected boolean printBufferdReportsInRunTime = false;

	/**
	 * Used to buffer reports when startBufferReports is called
	 */
	protected ArrayList<ReportElement> reportsBuffer = null;

	protected boolean buffering = false;

	public void report(String title, String message, ReportStatus status) {
		report(title, message, status, ReportAttribute.NONE);
	}

	public void report(String title, ReportStatus status) {
		report(title, null, status);
	}

	public void report(String title) {
		report(title, ReportStatus.REGULAR);
	}

	public void step(String stepDescription) {
		report(stepDescription, null, ReportStatus.PASS, ReportAttribute.STEP);
	}

	public void report(String title, Throwable t) {
		report(title, StringUtils.getStackTrace(t), ReportStatus.FAIL);
	}

	public void addLink(String title, String link) {		
		report(title, link, ReportStatus.REGULAR, ReportAttribute.LINK);
	}

	public void report(String title, ReportAttribute attribute){
		report(title,null, ReportStatus.PASS, attribute);
	}
	
	public void report(String title, String message, ReportAttribute attribute){
		report(title,message, ReportStatus.PASS, attribute);
	}
	
	public boolean isFailToPass() {
		return failToPass;
	}

	public void setFailToPass(boolean failToPass) {
		this.failToPass = failToPass;
	}

	public boolean isFailToWarning() {
		return failToWarning;
	}

	public void setFailToWarning(boolean failToWarning) {
		this.failToWarning = failToWarning;
	}

	public void startReport(String methodName, String parameters) {
		startReport(methodName, parameters, null, null);
	}

	public synchronized void endReport() {
		endReport(null, null);
	}

	public synchronized String getCurrentTestFolder() {
		String logDir = JSystemProperties.getInstance().getPreference(FrameworkOptions.LOG_FOLDER);
		String testDir = getValueFromTmpFile("test.dir.last");
		if (testDir != null) {
			File file = new File(logDir + File.separator + "current" + File.separator + testDir);
			if (!file.exists()) {
				file.mkdirs();
			}
			return logDir + File.separator + "current" + File.separator + testDir;
		}
		return logDir + File.separator + "current";
	}
	
	public String getLastReportFile() {
		try{
			Thread.sleep(200);
		}catch (Exception e) {
			log.warn("Thread sleep interrupted",e);
		}
		try {
			Properties p = FileUtils.loadPropertiesFromFile(CommonResources.TEST_INNER_TEMP_FILENAME);
			String value = p.getProperty(CommonResources.LAST_REPORT_NAME);
			return value == null? "" : value;
		} catch (IOException e) {
			log.warn("Failed reading last report file name",e);
			return "";
		}
	}
	
	private String getValueFromTmpFile(String key){
		Properties currentProperties = new Properties();
		try {
			currentProperties = FileUtils.loadPropertiesFromFile(CommonResources.TEST_INNER_TEMP_FILENAME);
			String value = currentProperties.getProperty(key);
			return value;
		} catch (Exception e) {
			log.warn("couldn't read the "+CommonResources.TEST_INNER_TEMP_FILENAME+" file");
		}
		return null;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public List<ReportElement> getReportsBuffer() {
		return reportsBuffer;
	}

	public void clearReportsBuffer() {
		boolean runGC = (reportsBuffer != null);
		reportsBuffer = null;
		if(runGC){
			System.gc();
		}
	}

	public void startBufferingReports() {
		startBufferingReports(printBufferdReportsInRunTime);
	}
	
	public void startBufferingReports(boolean printBufferdReportsInRunTime) {
		this.printBufferdReportsInRunTime = printBufferdReportsInRunTime;
		if (printBufferdReportsInRunTime){
			try {
				startLevel("Reports in buffer");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		buffering = true;		
	}
	
	public void stopBufferingReports() {
		buffering = false;
		if (printBufferdReportsInRunTime){
			try {
				stopLevel();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public void report(ReportElement report) {
		if(report.isStartLevel()){
			try {
				startLevel(report.getTitle());
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else if(report.isStopLevel()){
			try {
				stopLevel();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			ReportStatus status = switch (report.getStatus()) {
				case Reporter.PASS -> ReportStatus.PASS;
				case Reporter.FAIL -> ReportStatus.FAIL; 
				case Reporter.WARNING -> ReportStatus.WARNING;
				default -> ReportStatus.REGULAR;
			};

			ReportAttribute attribute = ReportAttribute.NONE;
			if (report.isBold())
				attribute = ReportAttribute.BOLD;
			if (report.isHtml())
				attribute = ReportAttribute.HTML;
			if (report.isLink())
				attribute = ReportAttribute.LINK;
			if (report.isStep())
				attribute = ReportAttribute.STEP;
			report(report.getTitle(), report.getMessage(), status, attribute);
		}		
	}
	
	protected void updateCurrentTest(Test test){
		currentTest = test;
		systemTest = null;
		if (currentTest instanceof SystemTest){
			systemTest = (SystemTest) currentTest;
		}else if (currentTest instanceof JSystemJUnit4ClassRunner.TestInfo){
			systemTest = ((JSystemJUnit4ClassRunner.TestInfo)currentTest).getSystemTest();
		}
		
	}

}
