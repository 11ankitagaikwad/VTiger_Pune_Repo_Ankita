package com.Client.VTiger.genericUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerUtility implements ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		System.out.println("on start");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("On Finish");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("On Test Start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("test passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Skipped");
	}
}
