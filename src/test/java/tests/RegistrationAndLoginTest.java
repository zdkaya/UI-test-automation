package tests;

import base.BaseTest;
import framework.config.ConfigReader;
import framework.pages.HomePage;
import framework.pages.LoginPage;
import framework.pages.RegisterPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationAndLoginTest extends BaseTest {

    private String registerNewUser() {
        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);

        String unique = String.valueOf(System.currentTimeMillis());
        String usernamePrefix = ConfigReader.get("register.usernamePrefix");
        String emailDomain = ConfigReader.get("register.emailDomain");
        String password = ConfigReader.get("register.password");

        String username = usernamePrefix + unique;
        String email = username + "@" + emailDomain;

        home.open();
        home.clickSignUp();
        register.register(username, email, password);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(
                        ExpectedConditions.urlContains("register")
                ));

        return email;
    }

    @Test
    void userCanRegister() {
        registerNewUser();
        Assertions.assertFalse(driver.getCurrentUrl().contains("register"));
    }

    @Test
    void userCanLogin() {
        String email = registerNewUser();
        String password = ConfigReader.get("register.password");

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.open();
        home.clickSignIn();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("login"));

        login.login(email, password);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(
                        ExpectedConditions.urlContains("login")
                ));

        Assertions.assertFalse(driver.getCurrentUrl().contains("login"));
    }

    @Test
    void cannotLoginWithWrongPassword() {
        String email = registerNewUser();

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.open();
        home.clickSignIn();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("login"));

        login.login(email, "wrongPassword");

        Assertions.assertTrue(login.getLoginErrorMessage().toLowerCase().contains("invalid"));
    }
}