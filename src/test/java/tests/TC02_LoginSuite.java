package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;
import testBase.TestBase;

public class TC02_LoginSuite extends TestBase {

    private HomePage homePage;
    private LoginPage loginPage;

    @Test(groups = {"sanity","master"})
    public void login(){

        try {
            logger.debug("Method start login");
            homePage = new HomePage(driver);
            loginPage = new LoginPage(driver);
            homePage.clickMyAccount();
            homePage.clickLoginButton();
            loginPage.enterEmail(p.getProperty("username"));
            loginPage.enterPassword(p.getProperty("password"));
            loginPage.clickLogin();

            MyAccountPage myAccountPage = new MyAccountPage(driver);
            logger.debug("method end");

//            Assert.assertEquals(myAccountPage.loginMsg(),"My Account");

            Assert.assertTrue(myAccountPage.confirmLogin(), "Login Failed");
        }

        catch (Exception e){
            System.out.println(e);

        }
    }
}
