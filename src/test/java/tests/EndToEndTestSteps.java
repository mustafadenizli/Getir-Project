package tests;
import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.CategoryPage;
import pages.HomePage;
import pages.ProductPage;
import utils.TestListener;

@Listeners(TestListener.class)
public class EndToEndTestSteps extends BaseTest{
    HomePage homePage;
    CategoryPage categoryPage;
    ProductPage productPage;

    @BeforeMethod
    public void initPages() {
        homePage = new HomePage(driver);
        categoryPage = new CategoryPage(driver);
        productPage = new ProductPage(driver);
    }

    @Test
    public void testGoToFitForm() {
        Assert.assertTrue(homePage.isHomePageLoaded(), "Homepage failed to load");
        homePage.acceptCookies();

        homePage.clickFitForm();
        Assert.assertTrue(categoryPage.isCategoryPageLoaded(), "Fit&FormPage failed to load");
        Assert.assertTrue(categoryPage.isBasketEmpty(), "Basket should be empty");

        categoryPage.clickGranolaSubCategory();

        WebElement cheapestProduct = categoryPage.getLowestPriceProduct();
        double categoryPrice = categoryPage.getPrice(cheapestProduct);

        categoryPage.clickProduct(cheapestProduct);
        Assert.assertTrue(productPage.isProductPageLoaded(), "ProductDetailsPage failed to load");

        double detailPrice = productPage.getProductPrice();

        Assert.assertEquals(detailPrice, categoryPrice, "Product price mismatch");
    }

}
