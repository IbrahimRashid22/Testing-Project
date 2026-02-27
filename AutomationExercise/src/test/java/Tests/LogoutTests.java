package Tests;

import Pages.HomePage;
import Pages.SignUp;
import org.testng.annotations.Test;

public class LogoutTests extends TestBase{
    HomePage homePage;
    SignUp signUp;
    @Test
    public void validateUserCanLoguot() {
        homePage = new HomePage(driver);
        signUp = new SignUp(driver);

        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        signUp.loginUser("hemara@gmail.com", "12345");
        homePage.clickOnLogout();
        homePage.assertThatUserIsLogedOut();
    }
}

