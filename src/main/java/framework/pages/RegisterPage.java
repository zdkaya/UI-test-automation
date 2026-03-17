package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[placeholder='Username']")
    WebElement usernameInput;

    @FindBy(css = "input[placeholder='Email']")
    WebElement emailInput;

    @FindBy(css = "input[placeholder='Password']")
    WebElement passwordInput;

    @FindBy(xpath = "//button[contains(text(),'Sign up')]")
    WebElement signUpButton;

    @FindBy(css = ".error-messages li")
    WebElement registerErrorMessage;

    public void register(String username, String email, String password) {
        type(usernameInput, username);
        type(emailInput, email);
        type(passwordInput, password);
        click(signUpButton);
    }

    public String getRegisterErrorMessage() {
        return getText(registerErrorMessage);
    }
}