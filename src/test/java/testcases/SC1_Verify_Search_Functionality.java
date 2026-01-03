package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Iphone;
import PageObjects.ProductSerach;
import base.baseClass;

public class SC1_Verify_Search_Functionality extends baseClass {

    @Test(priority = 2, enabled = true, groups = {"Smoke"}, dependsOnMethods = {"TC2_EnterInValidName"})
    public void TC1_EnterValidName() {

        ProductSerach search =
                new ProductSerach(getDriver());
        Iphone iphone =
                new Iphone(getDriver());

        search.searchProduct("iPhone");

        String actualResult = iphone.validateIphone();
        String expectedResult = "iPhone";

        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Valid product search failed"
        );
    }

    @Test(priority = 1, enabled = false, groups = {"Smoke"})
    public void TC2_EnterInValidName() {

        ProductSerach search =
                new ProductSerach(getDriver());

        search.searchProduct("XYZABC");

        String actualMessage =
                search.getInvalidSearchMessage();

        String expectedMessage =
                "There is no product that matches the search criteria.";

        Assert.assertEquals(
                actualMessage,
                expectedMessage,
                "Invalid product search message mismatch"
        );
    }
}
