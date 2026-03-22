package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyAccountPage extends BasePage{

    public MyAccountPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h2[text()='My Account']")
    private WebElement myAccountConMsg;


    @FindBy(xpath = "//div[@class=\"list-group\"]//a[text()='Logout']")
    private WebElement logoutBtn;

    public String loginMsg()
    {
        return wait.until(ExpectedConditions.visibilityOf(myAccountConMsg)).getText();
    }

    public boolean confirmLogin(){
        try {
           return myAccountConMsg.isDisplayed();
        }
        catch (Exception e){
            return false;
        }
    }

    public void clickLogout(){
        logoutBtn.click();
    }
}
