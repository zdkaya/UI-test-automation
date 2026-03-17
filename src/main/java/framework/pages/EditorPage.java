package framework.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EditorPage extends BasePage {

    public EditorPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[placeholder='Article Title']")
    WebElement titleInput;

    @FindBy(css = "input[placeholder=\"What's this article about?\"]")
    WebElement descriptionInput;

    @FindBy(css = "textarea[placeholder='Write your article (in markdown)']")
    WebElement bodyInput;

    @FindBy(css = "input[placeholder='Enter tags']")
    WebElement tagInput;

    @FindBy(xpath = "//button[contains(text(),'Publish Article')]")
    WebElement publishButton;

    public void createArticle(String title, String description, String body) {
        type(titleInput, title);
        type(descriptionInput, description);
        type(bodyInput, body);
        click(publishButton);
    }

    public void createArticle(String title, String description, String body, String tag) {
        type(titleInput, title);
        type(descriptionInput, description);
        type(bodyInput, body);
        type(tagInput, tag);
        tagInput.sendKeys(org.openqa.selenium.Keys.ENTER);
        click(publishButton);
    }

    public void editArticle(String newBody, String newTag) {
        bodyInput.clear();
        bodyInput.sendKeys(newBody);

        tagInput.clear();
        tagInput.sendKeys(newTag);
        tagInput.sendKeys(org.openqa.selenium.Keys.ENTER);

    click(publishButton);
}
}