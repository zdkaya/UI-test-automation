package tests;

import base.BaseTest;
import framework.config.ConfigReader;
import framework.pages.ArticlePage;
import framework.pages.EditorPage;
import framework.pages.HomePage;
import framework.pages.LoginPage;
import framework.pages.RegisterPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditArticleTest extends BaseTest {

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
    void userCanEditArticle() {
        String email = registerNewUser();
        String password = ConfigReader.get("register.password");

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        EditorPage editor = new EditorPage(driver);
        ArticlePage article = new ArticlePage(driver);

        String unique = String.valueOf(System.currentTimeMillis());
        String title = ConfigReader.get("article.titlePrefix") + " " + unique;
        String description = ConfigReader.get("article.description");
        String body = ConfigReader.get("article.body");

        String updatedBody = "Updated body " + unique;
        String updatedTag = "updatedtag" + unique;

        home.open();
        home.clickSignIn();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("login"));

        login.login(email, password);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(
                        ExpectedConditions.urlContains("login")
                ));

        home.clickNewArticle();
        editor.createArticle(title, description, body);

        home.open();
        home.clickGlobalFeed();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body"))
                        .getText()
                        .contains(title));

        article.openArticle(title);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body")).getText().contains(title));


        article.clickEdit();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("editor"));

        editor.editArticle(updatedBody, updatedTag);

        home.open();
        home.clickGlobalFeed();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body"))
                        .getText()
                        .contains(title));

        article.openArticle(title);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body"))
                        .getText()
                        .contains(updatedBody));

        Assertions.assertTrue(driver.findElement(By.tagName("body"))
                .getText()
                .contains(updatedBody));

        Assertions.assertTrue(driver.findElement(By.tagName("body"))
                .getText()
                .contains(updatedTag));
    }
}