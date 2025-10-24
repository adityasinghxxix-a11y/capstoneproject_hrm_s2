package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class validLoginPage {
	WebDriver driver;
	
	@FindBy (name = "username") WebElement username;
	@FindBy (name = "password") WebElement password;
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button") WebElement submit;

	
	public validLoginPage (WebDriver d)
	{
		driver = d;
		PageFactory.initElements(driver, this);
	}
	
	public void enterusername(String un) 
	{
		username.sendKeys(un);
	}
	
	public void enterpassword(String ps)
	{
		password.sendKeys(ps);
	}
	
	public void clicksubmit()
	{
		submit.click();
	}

}
