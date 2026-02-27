package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Products {
    WebDriver driver;

    public Products(WebDriver driver) {
        this.driver = driver;
    }
    //*********Locators********
    By products_Text = By.xpath("//h2[@class=\"title text-center\"]");
    By search_Product = By.id("search_product");
    By submit_search = By.id("submit_search");
    By blue_top_product = By.xpath("//div[@class=\"productinfo text-center\"]");
    By product1 = By.xpath("//a[@class=\"btn btn-default add-to-cart\"]");
    By continue_shopping = By.xpath("//button[@class=\"btn btn-success close-modal btn-block\"]");
    By viewProduct_btn = By.xpath("//a[@href=\"/product_details/1\"]");
    By cart_BT = By.xpath("//a[@href=\"/view_cart\"]");
    By womenCategory = By.xpath("//a[@href=\"#Women\"]");
    By womenCategory_Dress = By.xpath("//a[@href=\"/category_products/1\"]");
    By womenDress_Text = By.xpath("//div[@class=\"col-sm-9 padding-right\"]");

    //********Actions***********
    public void searchingMethod (String search)
    {
        driver.findElement(search_Product).sendKeys(search);
        driver.findElement(submit_search).click();
    }
    public void addProduct()
    {
        Actions actions = new Actions(driver);
        WebElement blueTopProduct = driver.findElement(product1);
        actions.moveToElement(blueTopProduct).perform();
       driver.findElement(product1).click();
       driver.findElement(continue_shopping).click();
    }
    public void viewProduct ()
    {
        driver.findElement(viewProduct_btn).click();
    }
    public void moveToCart()
    {
        driver.findElement(cart_BT).click();
    }
    public void chooseCategory()
    {
        driver.findElement(womenCategory).click();
        driver.findElement(womenCategory_Dress).click();

    }
    //*********Assertions******
    public void validateUserWillNavigateToProductsPage()
    {
        Assert.assertTrue(driver.findElement(products_Text).isDisplayed());
        Assert.assertEquals(driver.findElement(products_Text).getText(),"FEATURES ITEMS");


    }
    public void validateUserCanSearchForAProduct()
    {
        Assert.assertTrue(driver.findElement(blue_top_product).isDisplayed());
        Assert.assertTrue(driver.findElement(blue_top_product).getText().contains("Blue Top"));
    }
    public void validateUserNavigatedToWomenDressCategory()
    {
        Assert.assertTrue(driver.findElement(womenDress_Text).isDisplayed());
        Assert.assertTrue(driver.findElement(womenDress_Text).getText().contains("WOMEN - DRESS PRODUCTS"));
    }


}
