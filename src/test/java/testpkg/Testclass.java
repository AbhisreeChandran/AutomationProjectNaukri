package testpkg;


import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Pageclass;
import utilitypkg.Utilityclass;

public class Testclass extends Baseclass {
	@Test
	public void regtest() throws InterruptedException, AWTException
	{
		Pageclass ob=new Pageclass(driver);
		ob.TitleVerification();
		ob.logoverification();
		
		ob.registration();
		ob.RegistrationValues("devu", "devu@gmail.com", "devu654321", "9847686538");
		driver.navigate().back();
		
		
	String xl="C:\\Users\\HP\\Documents\\software testing\\datadriven1.xlsx";
	String Sheet="Sheet1";
	int rowCount=Utilityclass.getRowCount(xl, Sheet);
	System.out.println(rowCount);
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	for(int i=1;i<=rowCount;i++)
	{
		String username=Utilityclass.getCellValue(xl, Sheet, i, 0);
		String passwrd=Utilityclass.getCellValue(xl, Sheet, i, 1);
//		
		Thread.sleep(2000);
		ob.login();
		ob.loginValues(username, passwrd);
		Thread.sleep(2000);
		
		ob.loginbutton();
	}
		Thread.sleep(2000);
		
		ob.skillValues("software testing");
		ob.fresherdropdown();
		ob.locationValues("kochi");
	    ob.checkbox();
	    ob.switchToNewTab();

	    ob.regtoapply();
	    ob.RegistrationValues("sree", "abhisreekbm@gmail.com", "sreeram", "9188600928");
	    driver.navigate().back();
	    ob.mouseHower();
	   // Thread.sleep(2000);
	    driver.navigate().back();
	    Thread.sleep(2000);
	    driver.navigate().to("https://www.naukri.com/");

	}

	}



