package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;
import testBase.TestBase;

import java.util.Random;

public class TC01_RegistrationSuite extends TestBase {
    private String username;
    private String fname;
    private String lname;
    private String email;
    private String password;
    private String telephone;

    private HomePage homePage;
    private RegistrationPage registrationPage;

    @BeforeMethod
    public void createTestData() {
        username = "username" + new Random().nextInt(999);
        fname = "fname" + new Random().nextInt(9999);
        lname = "lname" + new Random().nextInt(99);
        email = "aniruddha" + new Random().nextInt(99) + "@gmail.com";
        password = "ABC@" + new Random().nextInt(999);
        telephone = "95" + new Random().nextLong(99999999);
    }

    @Test(groups = {"sanity","master"})
    public void accountRegister() throws InterruptedException {
        homePage = new HomePage(driver);
        homePage.clickMyAccount();
        homePage.clickRegButton();
        registrationPage = new RegistrationPage(driver);

        registrationPage.enterFname(fname);
        registrationPage.enterLname(lname);
        registrationPage.enterEmail(email);
        registrationPage.enterTelephone(telephone);
        registrationPage.enterPassword(password);
        registrationPage.enterConfirmPass(password);
        registrationPage.clickPrivacy();
        registrationPage.clickContinue();

        Assert.assertEquals(registrationPage.getConfirmMsg(), "Your Account Has Been Created!");
    }

}
