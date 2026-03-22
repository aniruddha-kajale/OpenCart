package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Register')]")
    private WebElement regBtn;

    @FindBy(xpath = "//a[contains(text(),'Login')]")
    private WebElement loginBtn;

    @FindBy(xpath = "//span[contains(text(),'My Account')]")
    private WebElement myAccount;

    public void clickRegButton() {
        wait.until(ExpectedConditions.elementToBeClickable(regBtn)).click();
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void clickMyAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccount)).click();
    }

}
