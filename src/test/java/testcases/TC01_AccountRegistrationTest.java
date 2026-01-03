package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPAge;
import PageObjects.HomePage;
import base.baseClass;
import utilities.Genericutils;

public class TC01_AccountRegistrationTest extends baseClass {

    @Test
    public void verify_Account_Registration() {

        try {
            // Home Page
            HomePage homePage = new HomePage(getDriver());

            homePage.clickMyAccount();
            homePage.clickRegister();

            // Account Registration Page
            AccountRegistrationPAge registerPage =
                    new AccountRegistrationPAge(getDriver());

            String firstName = Genericutils.randomString().toLowerCase();
            registerPage.setFirstName(firstName);

            String lastName = Genericutils.randomString().toUpperCase();
            registerPage.setLastName(lastName);

            String email =
                    Genericutils.randomAlphaNumeric() + "@gmail.com";
            registerPage.setEmail(email);

            String phone = Genericutils.randomNumber();
            registerPage.setTelephonel(phone);

            String password = Genericutils.randomAlphaNumeric();
            registerPage.setPassword(password);
            registerPage.enter_ConfirmPassword(password);
            
            
            registerPage.setPrivacy();
            registerPage.ClickContinue();

            String confirmationMsg =
                    registerPage.getConfirmationMsg();

            Assert.assertEquals(
                confirmationMsg,
                "Your Account Has Been Created!",
                "Account registration failed"
            );

        } catch (Exception e) {
            Assert.fail(
                "Exception occurred during account registration: "
                        + e.getMessage()
            );
        }
    }
}
