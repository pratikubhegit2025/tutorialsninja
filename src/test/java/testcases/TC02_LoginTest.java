package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import base.baseClass;

public class TC02_LoginTest extends baseClass {

    @Test(groups = {"Regression", "Master"})
    public void verify_Login() {

        try {
            // Home Page
            HomePage homePage = new HomePage(getDriver());
            homePage.clickMyAccount();
            homePage.clickLogin();

            // Login Page
            LoginPage loginPage = new LoginPage(getDriver());

            String userEmail = "testuser@gmail.com";
            String password = "test@123";

            loginPage.setEmailAddress(userEmail);
            loginPage.setPassword(password);
            loginPage.ClickLogin();

            // My Account Page
            MyAccountPage myAccountPage =
                    new MyAccountPage(getDriver());

            Assert.assertTrue(
                myAccountPage.isMyaccountPage(),
                "Failed to navigate to My Account page"
            );

            myAccountPage.ClickLogout();

        } catch (Exception e) {
            Assert.fail(
                "Exception occurred during login test: "
                        + e.getMessage()
            );
        }
    }
}
