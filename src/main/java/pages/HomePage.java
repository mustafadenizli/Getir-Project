package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

public class HomePage extends BasePage {
    private ElementHelper elementHelper;

    private By fitFormCategory = By.xpath("//span[contains(text(),'Fit & Form')]");
    private By acceptCookiesBtn = By.cssSelector("div[data-testid='cookie-permission']>div>div:nth-child(2)>div:nth-child(1)>button");
    private By homePageNavigation = By.cssSelector("nav[role='navigation']");

    public HomePage(WebDriver driver) {
        super(driver);
        elementHelper = new ElementHelper(driver);
    }

    public boolean isHomePageLoaded() {
        return elementHelper.isElementVisible(homePageNavigation);
    }

    public void acceptCookies() {
        WebElement acceptButton = elementHelper.findElement(acceptCookiesBtn);
        try {
            if (acceptButton.isDisplayed()) {
                acceptButton.click();
            }
        } catch (Exception e) {
            System.out.println("Cookies banner not displayed");
        }
    }

    public void clickFitForm() {
        elementHelper.scrollAndClick(fitFormCategory);
    }

}

