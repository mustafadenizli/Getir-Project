package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

import java.util.List;

public class CategoryPage {
    WebDriver driver;
    private ElementHelper elementHelper;
    private By basketEmptyMessage = By.xpath("//div[@data-testid='empty']//span/span");
    private By granolaSubCategory = By.linkText("Granola");
    private By productCards = By.xpath("//div[@data-testid='card']//article");
    private By productPrice = By.xpath("//div[@data-testid='card']//article//div[3]/span");
    private By productLink = By.xpath("//div[@data-testid='card']//article//a");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);
    }

    public boolean isCategoryPageLoaded() {
        return elementHelper.isUrlContains("fit-form");
    }

    public boolean isBasketEmpty() {
        return elementHelper.isDisplayed(basketEmptyMessage);
    }

    public void clickGranolaSubCategory() {
        elementHelper.click(granolaSubCategory);
    }

    public List<WebElement> getAllProducts() {
        return elementHelper.findElements(productCards);
    }

    public WebElement getLowestPriceProduct() {
        List<WebElement> products = getAllProducts();
        WebElement cheapest = products.get(0);
        double lowestPrice = getPrice(cheapest);

        for (WebElement product : products) {
            double price = getPrice(product);
            if (price < lowestPrice) {
                lowestPrice = price;
                cheapest = product;
            }
        }
        return cheapest;
    }

    public double getPrice(WebElement product) {
        String priceText = product.findElement(productPrice).getText();
        priceText = priceText.replaceAll("[^\\d,]", "").replace(",", ".");
        return Double.parseDouble(priceText);
    }

    public void clickProduct(WebElement product) {
        WebElement link = product.findElement(productLink);
        elementHelper.ClickWithWebElement(link);
    }
}
