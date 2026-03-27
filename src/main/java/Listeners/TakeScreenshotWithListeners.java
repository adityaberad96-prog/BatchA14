package Listeners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TakeScreenshotWithListeners extends DwsLogin implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
	System.out.println("onTestStart");	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
	System.out.println("onTestSuccess");	
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
		TakesScreenshot driver = null;
		TakesScreenshot ts=(TakesScreenshot)driver;
		String date=LocalDateTime.now().toString().replaceAll(":", "-");
		File from=ts.getScreenshotAs(OutputType.FILE);
		File to=new File("/com.crm.advanced_A14/src/test/resources/Screenshot.png");
        try {
        	FileHandler.copy(from, to);
        	Thread.sleep(1000);
        }
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
	}
	
	

}
