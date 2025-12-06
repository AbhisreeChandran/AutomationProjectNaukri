package pagepkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Pageclass {
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"root\"]/div[4]/div[2]/a/img")  
	WebElement logo;
	@FindBy(xpath="//*[@id=\"root\"]/div[7]/div/div/div[1]/div/div/div/div[1]/div/input")
	WebElement skill;
	@FindBy(xpath="//*[contains(text(),'Software Testing')]")
	WebElement testing;
	@FindBy(id="expereinceDD")
	WebElement fresher;
	@FindBy(xpath="//li[normalize-space()='1 year']")
	WebElement experience;
	@FindBy(xpath="//*[@id=\"root\"]/div[7]/div/div/div[5]/div/div/div/div[1]/div/input")
	WebElement location;
	@FindBy(xpath="//*[@id=\"root\"]/div[7]/div/div[1]/div[6]")
	WebElement searchbttn;
	@FindBy(xpath="//*[@id=\"register_Layer\"]")
	WebElement register;
	@FindBy(id="name")
	WebElement name;
	@FindBy(id="email")
	WebElement emailid;
	@FindBy(id="password")
	WebElement pass;
	@FindBy(id="mobile")
	WebElement mobile;
	@FindBy(xpath="/html/body/div/div/div/div[2]/div/div/div[1]/form/div[2]/div[4]/div[2]/div[2]/div[2]/p")
	WebElement status;
	@FindBy(xpath="/html/body/div/div/div/div[2]/div/div/div[1]/form/div[2]/div[7]/button")
	WebElement  Registerbttn;
	
	@FindBy(xpath="//*[@id=\"login_Layer\"]")
	WebElement login;
	@FindBy(xpath="/html/body/div[1]/div[4]/div[2]/div/div/div[2]/div/form/div[2]/input")
	WebElement username;
	@FindBy(xpath="//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[3]/input")
	WebElement passwrd;
	@FindBy(xpath="//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[6]/button")
	WebElement loginbttn;
	
	@FindBy(xpath="//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/a/i")
	WebElement crossbttn;
	
    @FindBy(xpath="/html/body/main/div/div/div[3]/div/div[3]/div[2]/a")
	WebElement completeprofile;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/span/div/div/div/div/div/div[2]/div[1]/div/div/ul/li[2]/a")
	WebElement upload;
	@FindBy(xpath="/html/body/div[3]/div[2]/div[4]/div/div[1]/div[2]")
	WebElement menu;
	
	@FindBy(xpath="/html/body/div[3]/div[2]/div[1]/div/span")
	WebElement search;
	
	
	
	
	
	
	public Pageclass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void TitleVerification()                                                            //title verification
	{
		String Actual=driver.getTitle();
		//System.out.println(Actual);
		String expected="Jobs - Recruitment - Job Search - Employment - Job Vacancies - Naukri.com";
		Assert.assertEquals(Actual, expected);
		System.out.println("Title verified successfully");
	}
	public void logoverification()                                                            //logo verification
	{
		boolean logoPresent=logo.isDisplayed();
		Assert.assertTrue(logoPresent);
		System.out.println("Success:The logo is displayed");
	}
	public void registration()
	{
		register.click();
	}
	public void RegistrationValues(String fullname,String email,String password,String Number)
	{
	 	name.sendKeys(fullname);
	 	emailid.sendKeys(email);
	 	pass.sendKeys(password);
	 	mobile.sendKeys(Number);
	 	status.click();
	 	JavascriptExecutor js=(JavascriptExecutor)driver;
	 	js.executeScript("window.scrollBy(0,300)","");
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 	Registerbttn.click();
	}
	public void skillValues(String skills) throws InterruptedException
	{
		Thread.sleep(2000);
		skill.sendKeys(skills);
		//testing.click();
	}
	public void fresherdropdown()
	{
		fresher.click();
		experience.click();
	}
	public void login()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		login.click();
	}
	public void loginValues(String user,String pass) throws InterruptedException
	{
		
		
		username.clear();
		username.sendKeys(user);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		passwrd.clear();
		passwrd.sendKeys(pass);
		
	}
	public void loginbutton()
	{
		loginbttn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		crossbttn.click();
	}



	
	public void profile()
	{
		
        menu.click();  
		
		
	}



	public void locationValues(String locations)
	{
		location.sendKeys(locations);
		searchbttn.click();
	}
	
	@FindBy(xpath="//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[1]/div[2]/div[1]/label/i")
	WebElement workmode;
	
	@FindBy(xpath="//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[3]/div[2]/div[1]/label/i")
	WebElement Dept;
	
	@FindBy(xpath="//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[4]/div[2]/div[1]/label/i")
	WebElement salary;
	
	@FindBy(xpath="//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[5]/div[2]/div[1]/label/i")
	WebElement corporate;
	
	@FindBy(xpath="//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[6]/div[2]/div[2]/label/i")
	WebElement role;
	
	@FindBy(xpath="//*[@id=\"listContainer\"]/div[2]/div/div[1]/div/div[6]/span[2]")
	WebElement save;
	
	@FindBy(xpath="//*[@id=\"listContainer\"]/div[2]/div/div[1]/div/div[1]/h2/a")
	WebElement job;
	@FindBy(xpath="//*[@id=\"login-apply-button\"]")
	WebElement logintoapply;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[3]/div[2]/div[2]/div/div[2]/div/form/div[2]/input")
	WebElement mailid;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[3]/div[2]/div[2]/div/div[2]/div/form/div[3]/input")
	WebElement paass;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[3]/div[2]/div[2]/div/div[2]/div/form/div[6]/button")
	WebElement submit;
	@FindBy(xpath="//*[@id=\"reg-apply-button\"]")
	WebElement reg;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[3]/div[2]/nav/ul/li[2]/a/div")
	WebElement companies;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[3]/div[2]/nav/ul/li[2]/div/ul[2]/li[3]/a/div")
	WebElement it;
	
	
	public void checkbox()
	{

		job.click();
		}
	public void switchToNewTab() 
	{
	    String parent = driver.getWindowHandle();

	    for (String tab : driver.getWindowHandles()) 
	    {
	        if (!tab.equals(parent)) 
	        {
	            driver.switchTo().window(tab);
	        }
	    }
	}
	public void regtoapply() {
		reg.click();
	}
	public void mouseHower()
	{
		Actions act=new Actions(driver);
		act.moveToElement(companies).perform();
		act.moveToElement(it).click().perform();
		JavascriptExecutor js1=(JavascriptExecutor)driver;
	 	js1.executeScript("window.scrollBy(0,500)","");
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 	
		
	}


	
	
	
	
	

}
