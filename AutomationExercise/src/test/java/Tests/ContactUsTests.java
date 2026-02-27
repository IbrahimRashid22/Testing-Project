package Tests;

import Pages.ContactUs;
import Pages.HomePage;
import Pages.TestCases;
import org.testng.annotations.Test;

public class ContactUsTests extends TestBase{
    HomePage homePage;
     ContactUs contactUs;
    @Test
    public void validateUserCanNavigateToContactUsPage()
    {
        contactUs = new ContactUs(driver);
        homePage = new HomePage(driver);
        homePage.navigateToHomePage();
        homePage.navigateToContactUsPage();
        contactUs.validateUserNavigatedToContactUsPage();
    }
}
