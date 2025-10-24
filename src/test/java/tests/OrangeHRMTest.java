package tests;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.AdminPage;

public class OrangeHRMTest {
    WebDriver driver;
    LoginPage login;
    AdminPage admin;

    @BeforeClass
    public void setup() {
        
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        login = new LoginPage(driver);
        admin = new AdminPage(driver);
    }
    @Test(priority = 1)
    public void loginTest() {
        login.login("Admin", "admin123");
    }
    @Test(priority = 2)
    public void verifyMenuAndOpenAdmin() throws Exception {
        admin.verifyLeftMenuCount();
    }
    @Test(priority = 3)
    public void searchByUserNameTest() throws Exception {
        admin.searchByUserName("Admin");
    }
    @Test(priority = 4)
    public void searchByUserRoleTest() throws Exception {
        admin.searchByUserRole("Admin");
    }

    @Test(priority = 5)
    public void searchByUserStatusTest() throws Exception {
        admin.searchByUserStatus("Enabled");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

