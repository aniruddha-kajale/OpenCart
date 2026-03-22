package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistrationPage extends BasePage {

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-username']")
    private WebElement username;

    @FindBy(xpath = "//input[@id='input-firstname']")
    private WebElement fname;

    @FindBy(xpath = "//input[@id='input-lastname']")
    private WebElement lname;

    @FindBy(xpath = "//input[@id='input-email']")
    private WebElement email;

    @FindBy(id = "input-telephone")
    private WebElement telephone;

    @FindBy(xpath = "//select[@id='input-country']")
    private WebElement countryDropdown;

    @FindBy(xpath = "//input[@id='input-password']")
    private WebElement password;

    @FindBy (id="input-confirm")
    private WebElement confrimPass;

    @FindBy(css = "input[name=\"agree\"]")
    private WebElement privacyBttn;

    @FindBy(css = "input[value=\"Continue\"]")
    private WebElement continueBtn;

    @FindBy(xpath = "//div[@id=\"content\"]//h1")
    private WebElement confirmMsg;




//    public void enterUsername(String username){
//        wait.until(ExpectedConditions.elementToBeClickable(this.username)).sendKeys(username);
//    }

    public void enterFname(String fname) {
        wait.until(ExpectedConditions.elementToBeClickable(this.fname)).sendKeys(fname);
    }

    public void enterLname(String lname) {
        wait.until(ExpectedConditions.elementToBeClickable(this.lname)).sendKeys(lname);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(this.email)).sendKeys(email);
    }

    public void enterTelephone(String number) {
        wait.until(ExpectedConditions.elementToBeClickable(telephone)).sendKeys(number);
    }

//    public void clickCouDropdown() {
//        wait.until(ExpectedConditions.visibilityOf(countryDropdown)).click();
//    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(this.password)).sendKeys(password);
    }

    public void enterConfirmPass(String cPass){
        wait.until(ExpectedConditions.elementToBeClickable(confrimPass)).sendKeys(cPass);
    }

    public void clickPrivacy(){
        wait.until(ExpectedConditions.elementToBeClickable(privacyBttn)).click();
    }
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public String getConfirmMsg(){
      return wait.until(ExpectedConditions.visibilityOf(confirmMsg)).getText();
    }
}
