package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[placeholder='Email']")
    WebElement emailInput;

    @FindBy(css = "input[placeholder='Password']")
    WebElement passwordInput;

    @FindBy(xpath = "//button[contains(text(),'Sign in')]")
    WebElement signInButton;

    @FindBy(css = ".error-messages li")
    WebElement loginErrorMessage;

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(signInButton);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }
}