package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import base.baseClass;
import utilities.ExcelUtility;

public class TC04_LoginDDT extends baseClass {

    @Test(dataProvider = "LoginData")
    public void verify_LoginDDT(
            String email,
            String password,
            String expectedResult) {

        try {
            // Home Page
            HomePage homePage = new HomePage(getDriver());
            homePage.clickMyAccount();
            homePage.clickLogin();

            // Login Page
            LoginPage loginPage = new LoginPage(getDriver());
            loginPage.setEmailAddress(email);
            loginPage.setPassword(password);
            loginPage.ClickLogin();

            // My Account Page
            MyAccountPage myAccountPage =
                    new MyAccountPage(getDriver());

            boolean isLoggedIn =
                    myAccountPage.isMyaccountPage();

            if (expectedResult.equalsIgnoreCase("Valid")) {

                Assert.assertTrue(
                        isLoggedIn,
                        "Login failed for valid credentials"
                );

                myAccountPage.ClickLogout();

            } else if (expectedResult.equalsIgnoreCase("Invalid")) {

                Assert.assertFalse(
                        isLoggedIn,
                        "Login succeeded for invalid credentials"
                );
            }

        } catch (Exception e) {
            Assert.fail(
                "Exception occurred during login DDT: "
                        + e.getMessage()
            );
        }
    }

    @DataProvider(name = "LoginData")
    public Object[][] getData() throws IOException {

        String path =
                System.getProperty("user.dir")
                        + "/testData/TestData.xlsx";

        ExcelUtility xlutil = new ExcelUtility(path);

        int rows = xlutil.getRowCount("Sheet1");
        int cols = xlutil.getCellCount("Sheet1", 1);

        Object[][] loginData = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {
                loginData[i - 1][j] =
                        xlutil.getCellData("Sheet1", i, j);
            }
        }
        return loginData;
    }
}
