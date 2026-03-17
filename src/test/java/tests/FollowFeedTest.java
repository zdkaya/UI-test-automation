package tests;

import framework.config.ConfigReader;
import framework.pages.EditorPage;
import framework.pages.HomePage;
import framework.pages.LoginPage;
import framework.pages.ProfilePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FollowFeedTest {

    private WebDriver driverA;
    private WebDriver driverB;

    private WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        return driver;
    }

    @AfterEach
    void tearDown() {
        if (driverA != null) {
            driverA.quit();
        }
        if (driverB != null) {
            driverB.quit();
        }
    }

    @Test
    void followedAuthorArticleAppearsInYourFeed() {

        driverA = createDriver();
        driverB = createDriver();

        String userAEmail = ConfigReader.get("users.userA.email");
        String userAPassword = ConfigReader.get("users.userA.password");

        String userBUsername = ConfigReader.get("users.userB.username");
        String userBEmail = ConfigReader.get("users.userB.email");
        String userBPassword = ConfigReader.get("users.userB.password");

        String unique = String.valueOf(System.currentTimeMillis());
        String title = ConfigReader.get("article.titlePrefix") + " " + unique;
        String description = ConfigReader.get("article.description");
        String body = ConfigReader.get("article.body");
        String tag = ConfigReader.get("article.tagPrefix") + unique;

        HomePage homeA = new HomePage(driverA);
        LoginPage loginA = new LoginPage(driverA);
        ProfilePage profileA = new ProfilePage(driverA);

        HomePage homeB = new HomePage(driverB);
        LoginPage loginB = new LoginPage(driverB);
        EditorPage editorB = new EditorPage(driverB);

        // User A login and follow User B
        homeA.openLoginPage();
        loginA.login(userAEmail, userAPassword);

        homeA.openUserProfile(userBUsername);
        profileA.waitForProfilePage(userBUsername);
        profileA.clickFollow();

        // User B login and create article
        homeB.openLoginPage();
        loginB.login(userBEmail, userBPassword);

        homeB.clickNewArticle();
        editorB.createArticle(title, description, body, tag);

        // Back to User A and verify in Your Feed
        homeA.open();
        homeA.clickMyFeed();
        driverA.navigate().refresh();
        homeA.clickMyFeed();

        new WebDriverWait(driverA, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body")).getText().contains(title));

        Assertions.assertTrue(
                driverA.findElement(By.tagName("body")).getText().contains(title)
        );
    }
}