package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By menuItems = By.xpath("//ul[@class='oxd-main-menu']/li");
    private By adminMenu = By.xpath("//span[text()='Admin']");
    private By usernameSearchBox = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By resetButton = By.xpath("//button[normalize-space()='Reset']");
    private By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");
    private By userRoleDropdown = By.xpath("//label[text()='User Role']/../following-sibling::div//div[@class='oxd-select-text-input']");
    private By userStatusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div//div[@class='oxd-select-text-input']");
    private By dropdownOptions = By.xpath("//div[@role='listbox']//span");

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verify side menu count and open Admin page
    public void verifyLeftMenuCount() throws InterruptedException {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(menuItems));
        System.out.println("Total Menu Items: " + items.size());
        for (WebElement item : items) {
            System.out.println(item.getText());
        }
        if (items.size() == 12) {
            System.out.println("Menu count is correct (12).");
        } else {
            System.out.println("Menu count incorrect: " + items.size());
        }

        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
        wait.until(ExpectedConditions.urlContains("admin/viewSystemUsers"));
        System.out.println("Admin page opened successfully.");
    }

    // Search by Username
    public void searchByUserName(String username) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameSearchBox)).clear();
        driver.findElement(usernameSearchBox).sendKeys(username);
        driver.findElement(searchButton).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
        int count = driver.findElements(tableRows).size();
        System.out.println("Search by Username (" + username + ") → Total records found: " + count);

        driver.findElement(resetButton).click();
        Thread.sleep(1000);
    }

    // Search by User Role
    public void searchByUserRole(String role) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        List<WebElement> roles = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        for (WebElement option : roles) {
            if (option.getText().equalsIgnoreCase(role)) {
                option.click();
                break;
            }
        }

        driver.findElement(searchButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
        int count = driver.findElements(tableRows).size();
        System.out.println("Search by User Role (" + role + ") → Total records found: " + count);

        driver.findElement(resetButton).click();
        Thread.sleep(1000);
    }

    // Search by User Status
    public void searchByUserStatus(String status) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(userStatusDropdown)).click();
        List<WebElement> statuses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        for (WebElement option : statuses) {
            if (option.getText().equalsIgnoreCase(status)) {
                option.click();
                break;
            }
        }

        driver.findElement(searchButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
        int count = driver.findElements(tableRows).size();
        System.out.println("Search by User Status (" + status + ") → Total records found: " + count);

        Thread.sleep(1000);
    }
}