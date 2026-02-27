package Tests;

import Pages.HomePage;
import Pages.TestCases;
import org.testng.annotations.Test;

public class TestCasesTests extends TestBase{
    HomePage homePage;
    TestCases testCases;

    @Test
    public void validateUserNavigatedToTestCasesPage()
    {
     homePage = new  HomePage(driver);
     testCases = new TestCases(driver);
     homePage.navigateToHomePage();
     homePage.navigateToTestCasesPage();
     testCases.validateUserNavigatedToTestcasesPage();
    }
}
