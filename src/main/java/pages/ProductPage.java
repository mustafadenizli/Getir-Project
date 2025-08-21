package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class ProductPage {
    WebDriver driver;
    private ElementHelper elementHelper;

    private By productPrice = By.cssSelector("div[data-testid='mainLayout']>main>div>div>div:nth-child(2)>span");
    private By productTitle = By.cssSelector("h2[data-testid='title']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);
    }

    public boolean isProductPageLoaded() {
        return elementHelper.isElementVisible(productTitle);
    }

    public double getProductPrice() {
        String priceText = elementHelper.findElement(productPrice).getText()
                .replace("₺", "")
                .trim();
        return Double.parseDouble(priceText.replace(",", "."));
    }
}
