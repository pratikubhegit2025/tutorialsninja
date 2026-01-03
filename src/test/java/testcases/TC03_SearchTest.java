package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjects.searchPage;
import base.baseClass;

public class TC03_SearchTest extends baseClass {

    @Test(
        dataProvider = "searchData",
        groups = {"Regression", "Sanity"}
    )
    public void testSearchFunctionality(
            String keyword,
            boolean isValidProduct) {

        searchPage searchPageObj =
                new searchPage(getDriver());

        searchPageObj.enterSearchKeyword(keyword);
        searchPageObj.clickSearchButton();

        if (isValidProduct) {
            Assert.assertTrue(
                searchPageObj.isProductDisplayed(),
                "Expected product not found for keyword: " + keyword
            );
        } else {
            Assert.assertFalse(
                searchPageObj.isProductDisplayed(),
                "Unexpected product found for invalid keyword: " + keyword
            );
        }
    }

    @DataProvider(name = "searchData")
    public Object[][] getSearchData() {
        return new Object[][]{
            {"Samsung", true},
            {"iphone", true},
            {"Macbook", true},
            {"XYZABC", false}
        };
    }
}
