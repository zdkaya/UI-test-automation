package framework.pages;

import framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Sign up")
    WebElement signUpLink;

    @FindBy(linkText = "Sign in")
    WebElement signInLink;

    @FindBy(linkText = "New Article")
    WebElement newArticleLink;

    @FindBy(linkText = "My Feed")
    WebElement myFeedLink;

    @FindBy(linkText = "Global Feed")
    WebElement globalFeedLink;

    @FindBy(linkText = "Settings")
    WebElement settingsLink;

    @FindBy(css = "a[href='#/my-profile']")
    WebElement myProfileLink;

    public void open() {
        driver.get(ConfigReader.get("app.baseUrl"));
    }

    public void clickSignUp() {
        click(signUpLink);
    }

    public void clickSignIn() {
        click(signInLink);
    }

    public void clickNewArticle() {
        click(newArticleLink);
    }

    public void clickMyFeed() {
        click(myFeedLink);
    }

    public void clickGlobalFeed() {
        click(globalFeedLink);
    }

    public void clickSettings() {
        click(settingsLink);
    }

    public void clickMyProfile() {
        click(myProfileLink);
    }

    public void openLoginPage() {
        driver.get(ConfigReader.get("app.baseUrl") + "/#/login");
    }

    public void clickTag(String tag) {
        driver.findElement(org.openqa.selenium.By.linkText(tag)).click();
    }

    public void openUserProfile(String username) {
        driver.get(ConfigReader.get("app.baseUrl") + "/#/profile/" + username);
    }
    public void openSettings() {
        driver.get(ConfigReader.get("app.baseUrl") + "/#/settings");
    }
}