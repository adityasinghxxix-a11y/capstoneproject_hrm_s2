package tests;

import org.testng.annotations.Test;

import pages.validLoginPage;

import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class validLoginTest {

	WebDriver driver;
	validLoginPage v1;
	
  @Test
  public void loginprocess() {
	  v1.enterusername("Admin");
	  v1.enterpassword("admin123");
	  v1.clicksubmit();
  }
  @BeforeTest
  public void beforeTest() throws InterruptedException {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  
	  Thread.sleep(5000);
	  v1 = new validLoginPage(driver);
	  
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("Login is successful");
	  driver.quit();
  }

}