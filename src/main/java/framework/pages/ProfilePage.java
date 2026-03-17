package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    private final By profileName = By.cssSelector(".user-info h4");
    private final By followButton = By.cssSelector(".user-info button.btn.btn-sm.btn-outline-secondary");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public void waitForProfilePage(String username) {
        wait.until(ExpectedConditions.urlContains("/profile/" + username));
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileName));
        wait.until(ExpectedConditions.textToBe(profileName, username));
    }

    public void clickFollow() {
            wait.until(d -> {
                try {
                    d.findElement(followButton).click();
                    return true;
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            });
    }
}