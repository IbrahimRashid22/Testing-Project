package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class TestCases {
    WebDriver driver;

    public TestCases(WebDriver driver) {
        this.driver = driver;

    }
    // ***********locators*********
    By testCasesText = By.xpath("//div[@class=\"col-sm-9 col-sm-offset-1\"]");

    // ================ Actions ===============


    // ================= Assertions ===============
    public void validateUserNavigatedToTestcasesPage()
    {
        Assert.assertTrue(driver.findElement(testCasesText).isDisplayed());
        Assert.assertEquals(driver.findElement(testCasesText).getText(),"TEST CASES");
    }
}
