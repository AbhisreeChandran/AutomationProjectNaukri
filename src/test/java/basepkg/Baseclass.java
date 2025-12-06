package basepkg;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Baseclass {
	public static WebDriver driver;
	 public ExtentReports extent;
	    public ExtentTest test;

	    // Report configuration
	    @BeforeTest
	    public void reportSetup()
	    {
	        ExtentSparkReporter reporter = new ExtentSparkReporter("./Reportnaukri/ExtentReport.html");
	        extent = new ExtentReports();
	        extent.attachReporter(reporter);

	        extent.setSystemInfo("Project", "Naukri website Automation");
	        extent.setSystemInfo("Tester", "Abhisree");
	        extent.setSystemInfo("Browser", "Chrome");
	    }
	@BeforeClass
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
	}
	@BeforeMethod
    public void startTest(Method method)
    {
        test = extent.createTest(method.getName());
    }

    // Result status logging
    @AfterMethod
    public void getResult(ITestResult result)
    {
        if(result.getStatus() == ITestResult.SUCCESS)
        {
            test.log(Status.PASS, "Test Passed");
        }
        else if(result.getStatus() == ITestResult.FAILURE)
        {
            test.log(Status.FAIL, "Test Failed");
            test.log(Status.FAIL, result.getThrowable());
        }
        else if(result.getStatus() == ITestResult.SKIP)
        {
            test.log(Status.SKIP, "Test Skipped");
        }
    }

    // Close report
    @AfterTest
    public void tearDownReport()
    {
        extent.flush();
    }
}



