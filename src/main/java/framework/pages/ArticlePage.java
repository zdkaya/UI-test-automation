package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ArticlePage extends BasePage {
    public ArticlePage(WebDriver driver) {
        super(driver);
    }
    @FindBy(css = ".banner h1")
    WebElement articleTitle;

    @FindBy(xpath = "//button[contains(text(),'Delete Article')]")
    WebElement deleteArticleButton;

    @FindBy(css = ".article-actions .btn-outline-secondary")
    WebElement editButton;

    public void clickEdit() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        editButton.click();
    }

    public String getArticleTitle() {
        return getText(articleTitle);
    }

    public void deleteArticle() {
        click(deleteArticleButton);
    }

    public boolean isArticleVisible(String title) {
        return driver.getPageSource().contains(title);
    }

    public void openArticle(String title) {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//a[contains(.,'" + title + "')]")
        )).click();
    }
}