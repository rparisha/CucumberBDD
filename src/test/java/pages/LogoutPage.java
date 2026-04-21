package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LogoutPage {
    WebDriver driver;

    // Locators
    private By profileDropdown = By.cssSelector("p.oxd-userdropdown-name");
    private By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openProfileDropdown() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement profile = wait.until(
            ExpectedConditions.elementToBeClickable(profileDropdown)
        );
        profile.click();
    }

    public void clickLogout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logout = wait.until(
            ExpectedConditions.elementToBeClickable(logoutLink)
        );
        logout.click();
    }
}
