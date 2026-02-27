package Tests;

import Pages.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;

public class ProductsTests extends TestBase{
    HomePage homePage;
    Products products;
    ViewProducts viewProducts;
    Cart cart;
    SignUp signUp;
    SignUpForm signUpForm;
    Payment payment;
    @Test
    public void validateUserCanNavigateToProductsPage()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.validateUserWillNavigateToProductsPage();
    }
    @Test
    public void validateUserCanSearchForProduct()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.searchingMethod("Blue Top");
        products.validateUserCanSearchForAProduct();
    }
    @Test
    public void validateUserCanAddProduct()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.addProduct();
    }
    @Description("Test Case 13: Verify Product quantity in Cart")
    @Test
    public void checkingTheProductQuantityInCart()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        viewProducts = new ViewProducts(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.viewProduct();
        viewProducts.sendQuantity("4");
        cart.validateTheQuantity("4");
    }
    @Description("Test Case 14: Place Order: Register while Checkout")
    @Test
    public void registerAfterCheckOut()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        signUp = new SignUp(driver);
        signUpForm = new SignUpForm(driver);
        payment = new Payment(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.addProduct();
        products.moveToCart();
        cart.moveToCheckOut();
        cart.proceedToRegister();
        signUp.signUpNewUser("ibraa");
        signUpForm.enterUserData("124345","ibrahim","rashid","vois","cairo","mansoura","India","delhi",",rfp","235","12345");
        signUpForm.createAccount();
        signUp.validateNewUserCreated();
        products.moveToCart();
        cart.moveToCheckOut();
        cart.addDescription("blah blah blah");
        payment.addCardDetails("ibaarrf","123456789","123","12","2026");
        payment.validateThatOrderWasPlacedSuccessfully();
        homePage.deleteAccount();
      //  homePage.validateThatAccountWasDeleted();
    }
    @Description("Test Case 17: Remove Products From Cart")
    @Test
    public void validateUserCanRemoveAnItemFromCart()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        viewProducts = new ViewProducts(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.addProduct();
        products.moveToCart();
        cart.removeFromCart();
        // مش عارف
        //cart.validateTheCartIsEmptyAfterRemoving();
    }
    @Test
    public void validateUserCanViewCategory()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.chooseCategory();
       products.validateUserNavigatedToWomenDressCategory();
    }
    @Test
    public void registerBeforeCheckOut()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        signUp = new SignUp(driver);
        signUpForm = new SignUpForm(driver);
        payment = new Payment(driver);
        signUpForm = new SignUpForm(driver);
        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        signUp.signUpNewUser("ibrahim");
        signUpForm.chooseGender();
        signUpForm.chooseDate("22","1","2002");
        signUpForm.enterUserData("124345","ibrahim","rashid","vois","cairo","mansoura","India","delhi",",rfp","235","12345");
        signUpForm.createAccount();
        homePage.navigateToProductsPage();
        products.addProduct();
        products.moveToCart();
        cart.moveToCheckOut();
        cart.addDescription("blah blah blah");
        payment.addCardDetails("ibaarrf","123456789","123","12","2026");
        payment.validateThatOrderWasPlacedSuccessfully();
        homePage.deleteAccount();
    }
    @Test
    public void loginBeforeCheckOut()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        signUp = new SignUp(driver);
        payment = new Payment(driver);
        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        signUp.loginUser("hemara87940@gmail.com", "12345");
        homePage.navigateToProductsPage();
        products.addProduct();
        products.moveToCart();
        cart.moveToCheckOut();
        cart.addDescription("blah blah blah");
        payment.addCardDetails("ibaarrf","123456789","123","12","2026");
        payment.validateThatOrderWasPlacedSuccessfully();
        homePage.deleteAccount();
    }
    @Test
    public void addReviewOnProduct()
    {
        products = new Products(driver);
        homePage = new HomePage(driver);
        cart = new Cart(driver);
        viewProducts = new ViewProducts(driver);
        homePage.navigateToHomePage();
        homePage.navigateToProductsPage();
        products.viewProduct();
        viewProducts.addReview("ibrahim", "hemarashid@gmail.com","not good");
    }


}

