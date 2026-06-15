package Pages;

import Utilities.ElementActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;


public class Cart {
    WebDriver driver;
    WebDriverWait wait ;

    public Cart(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    }
    //*******Locators********
    By cart_Quantity = By.className("cart_quantity");
    By checkout_BT = By.xpath("//a[@class=\"btn btn-default check_out\"]");
    By loginAfterCheckOut = By.xpath("//div[@class=\"modal-body\"]//a");
    By textArea = By.className("form-control");
    By placeOrder = By.xpath("//a[@href=\"/payment\"]");
    By remove_BT = By.xpath("//a[@data-product-id=\"1\"]");
    By emptyCartText = By.xpath("//*[@id=\"empty_cart\"]/p");

    //********Actions********
    public void moveToCheckOut()
    {
        driver.findElement(checkout_BT).click();
    }
    public void proceedToRegister()
    {
        driver.findElement(loginAfterCheckOut).click();
    }

    public void addDescription(String discrip)
    {
        ElementActions.type(driver , placeOrder , discrip);
        ElementActions.click(driver , placeOrder);
    }
    public void removeFromCart()
    {
//        Actions actions = new Actions(driver);
//        WebElement blueTopProduct = driver.findElement(remove_BT);
//        actions.moveToElement(blueTopProduct).perform();
//        driver.findElement(remove_BT).click();
        ElementActions.hover(driver , remove_BT);
        ElementActions.click(driver , remove_BT);
    }
    //********assertions*******
    public void validateTheQuantity(String quantity)
    {
        Assert.assertTrue(driver.findElement(cart_Quantity).isDisplayed());
        Assert.assertEquals(driver.findElement(cart_Quantity).getText(),quantity);
    }
    public void validateTheCartIsEmptyAfterRemoving()
    {
        Assert.assertTrue(driver.findElement(emptyCartText).isDisplayed());
        Assert.assertTrue(driver.findElement(emptyCartText).getText().contains("Cart is empty! Click here to buy products."));
    }
}

