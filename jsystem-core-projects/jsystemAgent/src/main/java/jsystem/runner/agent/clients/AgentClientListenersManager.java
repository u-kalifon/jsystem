/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package jsystem.runner.agent.clients;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.management.Notification;
import javax.management.NotificationListener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jsystem.framework.fixture.Fixture;
import jsystem.framework.report.JSystemListeners;
import jsystem.framework.report.ReportElement;
import jsystem.framework.report.TestInfo;
import jsystem.framework.scenario.JTestContainer;
import jsystem.framework.scenario.Parameter;
import jsystem.framework.scenario.Scenario;
import jsystem.framework.scenario.ScenarioChangeType;
import jsystem.framework.scenario.flow_control.AntForLoop;
import jsystem.runner.ErrorLevel;
import jsystem.runner.agent.notifications.RunnerNotification;
import junit.framework.AssertionFailedError;
import junit.framework.Test;

/**
 * Dispatches jsystem events to registered listeners.<br>
 * Each method is invoked by a corresponding {@link RunnerNotification}.
 *  
 * @author goland
 */
public class AgentClientListenersManager implements JSystemListeners,NotificationListener  {
	private static Logger log = LoggerFactory.getLogger(AgentClientListenersManager.class);
	private Set<Object> listeners;
	
	public AgentClientListenersManager(){
		listeners = new HashSet<Object>();
	}

	public void addListener(Object listener) {
		listeners.add(listener);
	}

	public void removeListener(Object listener) {
		listeners.remove(listener);
	}

	
	public void addError(Test test, String message, String stack) {
		invokeMethod("addError",new Object[]{test,message,stack},new Class[]{Test.class,String.class,String.class});

	}

	public void addFailure(Test test, String message, String stack,
			boolean analyzerException) {
		invokeMethod("addFailure",new Object[]{test,message,stack,analyzerException},new Class[]{Test.class,String.class,String.class,boolean.class});

	}

	public void blockReporters(boolean block) {
		invokeMethod("blockReporters",new Object[]{block},new Class[]{boolean.class});
	}

	public boolean getLastTestFailed() {
		return false;
	}

	public boolean isPause() {
		return false;
	}

	public void setDate(String date) {
		invokeMethod("setDate",new Object[]{date},new Class[]{String.class});
	}

	public void aboutToChangeTo(Fixture fixture) {
		invokeMethod("aboutToChangeTo",new Object[]{fixture},new Class[]{Fixture.class});

	}

	public void endFixturring() {
		invokeMethod("endFixturring",null,null);

	}

	public void fixtureChanged(Fixture fixture) {
		invokeMethod("fixtureChanged",new Object[]{fixture},new Class[]{Fixture.class});

	}

	public void startFixturring() {
		invokeMethod("startFixturring",null,null);

	}

	public void sutChanged(String sutName) {
		invokeMethod("sutChanged",new Object[]{sutName},new Class[]{String.class});

	}

	public void scenarioChanged(Scenario current,ScenarioChangeType type) {
		invokeMethod("scenarioChanged",new Object[]{current,type},new Class[]{Scenario.class,ScenarioChangeType.class});
	}

	public void scenarioDirectoryChanged(File directory) {
		invokeMethod("scenarioDirectoryChanged",new Object[]{directory},new Class[]{File.class});

	}

	public void addWarning(Test test) {
		invokeMethod("addWarning",new Object[]{test},new Class[]{Test.class});

	}

	public void endRun() {
		invokeMethod("endRun",null,null);

	}

	public void startTest(TestInfo testInfo) {
		invokeMethod("startTest",new Object[]{testInfo},new Class[]{TestInfo.class});

	}

	public void addError(Test arg0, Throwable arg1) {
		invokeMethod("addError",new Object[]{arg0,arg1},new Class[]{Test.class,Throwable.class});

	}

	public void addFailure(Test arg0, AssertionFailedError arg1) {
		invokeMethod("addFailure",new Object[]{arg0,arg1},new Class[]{Test.class,AssertionFailedError.class});

	}

	public void endTest(Test arg0) {
		invokeMethod("endTest",new Object[]{arg0},new Class[]{Test.class});

	}

	public void startTest(Test arg0) {
		invokeMethod("startTest",new Object[]{arg0},new Class[]{Test.class});

	}

	public void addLink(String title, String link) {
		invokeMethod("addLink",new Object[]{title,link},new Class[]{String.class,String.class});

	}

	public void addProperty(String key, String value) {
		invokeMethod("addProperty",new Object[]{key,value},new Class[]{String.class,String.class});

	}

	public void clearReportsBuffer() {
		invokeMethod("clearReportsBuffer",null,null);

	}

	public void endReport() {
		invokeMethod("endReport",null,null);

	}

	public void endReport(String steps, String failCause) {
		invokeMethod("endReport",new Object[]{steps,failCause},new Class[]{String.class,String.class});

	}

	public String getCurrentTestFolder() {
		return null;
	}
	
	public String getLastReportFile() {
		return null;
	}

	public List<ReportElement> getReportsBuffer() {
		return null;
	}

	public boolean isFailToPass() {
		return false;
	}

	public boolean isFailToWarning() {
		return false;
	}

	@Deprecated 
	public void report(String title) {
		invokeMethod("report", new Object[]{title}, new Class[]{String.class});
	}

	public void report(String title, Throwable t) {
		invokeMethod("report",new Object[]{title,t}, new Class[]{String.class, Throwable.class});
	}
	
	@Deprecated 
	public void report(String title, ReportAttribute attribute) {
		invokeMethod("report", new Object[]{title, attribute}, new Class[]{String.class, ReportAttribute.class});
	}
	
	public void report(String title, ReportStatus status) {
		invokeMethod("report", new Object[]{title, status}, new Class[]{String.class, ReportStatus.class});
	}
	
	@Deprecated 
	public void report(String title, String message) {
		invokeMethod("report", new Object[]{title, message}, new Class[]{String.class, String.class});
	}
	
	@Deprecated 
	public void report(String title, String message, ReportAttribute attribute) {
		invokeMethod("report", new Object[]{title, message, attribute}, new Class[]{String.class, String.class, ReportAttribute.class});
	}

	public void report(String title, String message, ReportStatus status) {
		invokeMethod("report", new Object[]{title, message, status}, new Class[]{String.class, String.class, ReportStatus.class});
	}

	public void report(String title, String message, ReportStatus status, ReportAttribute attribute) {
		invokeMethod("report", new Object[]{title, message, status, attribute}, new Class[]{String.class, String.class, ReportStatus.class, ReportAttribute.class});
	}

	public void saveFile(String fileName, byte[] content) {
		invokeMethod("saveFile",new Object[]{fileName,content},new Class[]{String.class,byte[].class});
	}

	public void setData(String data) {
		invokeMethod("setData",new Object[]{data},new Class[]{String.class});
	}

	public void setFailToPass(boolean failToPass) {
		invokeMethod("setFailToPass",new Object[]{failToPass},new Class[]{boolean.class});
	}

	public void setFailToWarning(boolean failToWarning) {
		invokeMethod("setFailToWarning",new Object[]{failToWarning},new Class[]{boolean.class});
	}

	public void setSilent(boolean status) {
		invokeMethod("setSilent",new Object[]{status},new Class[]{boolean.class});
	}
	
	public int showConfirmDialog(String title, String message, int optionType,
			int messageType) {
		return (Integer)invokeMethod("showConfirmDialog",new Object[]{title,message,optionType,messageType},new Class[]{String.class,String.class,int.class,int.class});
	}

	public void startBufferingReports() {
		invokeMethod("startBufferingReports",null,null);
	}

	public void startBufferingReports(boolean printBufferdReportsInRunTime) {
		invokeMethod("startBufferingReports",new Object[]{printBufferdReportsInRunTime},null);
	}
	
	public void startLevel(String level)
			throws IOException {
		invokeMethod("startLevel",new Object[]{level},new Class[]{String.class});
	}

	public void startReport(String methodName, String parameters) {
		invokeMethod("startReport",new Object[]{methodName,parameters},new Class[]{String.class,String.class});

	}

	public void startReport(String methodName, String parameters,String classDoc, String testDoc) {
		invokeMethod("startReport",new Object[]{methodName,parameters,classDoc,testDoc},new Class[]{String.class,String.class,String.class,String.class});
	}

	public void step(String stepDescription) {
		invokeMethod("step",new Object[]{stepDescription},new Class[]{String.class});
	}

	public void stopBufferingReports() {
		invokeMethod("stopBufferingReports",null,null);
	}

	public void stopLevel() throws IOException {
		invokeMethod("stopLevel",null,null);
	}

	public void errorOccured(String title, String message, ErrorLevel level) {
		invokeMethod("errorOccured",new Object[]{title,message,level},new Class[]{String.class,String.class,ErrorLevel.class});
	}
	public void executionEnded(String scenarioName) {
		invokeMethod("executionEnded",new Object[]{scenarioName},new Class[]{String.class});
	}

	public void remoteExit() {
		invokeMethod("remoteExit",null,null);
	}

	public void remotePause() {
		invokeMethod("remotePause",null,null);
	}
	
	@Override
	public void initReporters(){
		invokeMethod("init",null,null);
	}

	@Override
	public void saveState(Test t) throws Exception {
	}
	
	public void handleNotification(Notification notification, Object handback) {
		log.debug("Got event: " + notification.getType() + " " + notification.getSource());
		if ((notification instanceof RunnerNotification)){
			((RunnerNotification)notification).invokeDispatcher(this);
		}
		invokeMethod("handleNotification",new Object[]{notification,handback},new Class[] {Notification.class,Object.class});
	}

	private Object invokeMethod(String methodName, Object[] objects, Class<?>[] classes){
		Method method =null;
		Object retVal = null;
		Object[] listenersObj = listeners.toArray(new Object[0]);
		for (Object o:listenersObj){
			try {
				method = o.getClass().getMethod(methodName, classes);
			} catch (Exception e) {
				log.error(methodSignature(methodName, classes) + " was not found in " + o.getClass().getName());
				continue;
			}		
			try {
				retVal = method.invoke(o, objects);
			} catch (Throwable t) {
				log.error("Failed executing method " + methodSignature(methodName, classes) + " on " + o.getClass().getName(), t);
			}
		}
		return retVal;
	}

	private String methodSignature(String methodName, Class<?>[] classes) {
		StringBuilder signature = new StringBuilder(methodName);
		signature.append("(");
		for (int i = 0; i < classes.length; i++) {
			if (i > 0) {
				signature.append(", ");
			}
			// You can use getTypeName() for full generics (e.g., List<String>)
			// or getSimpleName() to omit package names (e.g., java.lang.String vs String)
			signature.append(classes[i].getSimpleName());
		}
		signature.append(")");
		return signature.toString();
	}

	@Override
	public void endContainer(JTestContainer container) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void endLoop(AntForLoop loop, int count) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void startContainer(JTestContainer container) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void startLoop(AntForLoop loop, int count) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void closeAllLevels() throws IOException {
		invokeMethod("startLevel",new Object[]{},new Class[]{});
	}

	@Override
	public void scenarioDirtyStateChanged(Scenario s, boolean isDirty) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void testParametersChanged(String testIIUUD, Parameter[] oldValues,
			Parameter[] newValues) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setContainerProperties(int ancestorLevel, String key,
			String value) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void flushReporters() {
		// TODO Auto-generated method stub
		
	}
	
}
