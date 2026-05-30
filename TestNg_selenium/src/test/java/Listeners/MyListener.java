package Listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;


//onTestStart()
//onTestSuceess()
//onTestFailure()
//onTestSkipped()
//onStart()
//onFinish()



public class MyListener implements ITestListener{
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test case started sucessfully");
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test case has completed");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test case has failed due to some intruption");
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test case has skipped");
	}
	@Override
	public void onStart(org.testng.ITestContext content)
	{
		System.out.println("Execution started ");
	}
	@Override
	public void onFinish(org.testng.ITestContext content)
	{
		System.out.println("Execution finish ");
	}
	
	

}
