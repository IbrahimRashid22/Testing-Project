package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;

    }
// ***********locators*********
    By signupbutton = By.xpath("//a[@href=\"/login\"]");
    By logout_button = By.xpath("//a[@href=\"/logout\"]");
    By testCases = By.xpath("//a[@href=\"/test_cases\"]/i");
    By contactUs = By.xpath("//a[@href=\"/contact_us\"]");
    By products = By.xpath("//a[@href=\"/products\"]");
    By delete_BT = By.xpath("//a[@href=\"/logout\"]");
    By accountDeleted_Text = By.xpath("//h2[@data-qa=\"account-deleted\"]");
 // ================ Actions ===============
    public void navigateToHomePage()
    {
        driver.get("https://automationexercise.com/");
    }
    public void clickOnSignUp()
    {
        driver.findElement(signupbutton).click();
    }
    public void clickOnLogout (){
        driver.findElement(logout_button).click();
    }
    public void navigateToTestCasesPage()
    {
        driver.findElement(testCases).click();
    }
    public void navigateToContactUsPage()
    {
        driver.findElement(contactUs).click();
    }
    public void navigateToProductsPage()
    {
        driver.findElement(products).click();
    }
    public void deleteAccount()
    {
     driver.findElement(delete_BT).click();
    }


// ================= Assertions ===============
    public void assertThatUserIsLogedOut()
    {
        Assert.assertTrue(driver.findElement(signupbutton).isDisplayed());
    }
    public void validateThatAccountWasDeleted()
    {
        Assert.assertTrue(driver.findElement(accountDeleted_Text).isDisplayed());
        Assert.assertEquals(driver.findElement(accountDeleted_Text).getText(),"ACCOUNT DELETED!");
    }


}
