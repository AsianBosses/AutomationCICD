package StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Selenium.PageObject.CartPage;
import Selenium.PageObject.CheckoutPage;
import Selenium.PageObject.ConfirmationPage;
import Selenium.PageObject.LoginPage;
import Selenium.PageObject.ProductCatalog;
import TestComponent.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest {

	public LoginPage lp;
	public ProductCatalog productCatalog;
	public ConfirmationPage confirmPage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		lp = launchApplication();
		// code
	}

	// Given Logged in with phoboi1@gmail.com and password Manster1
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_In_With_Username_and_Password(String username, String password) {
		productCatalog = loginObj.loginApplication(username, password);

	}

	// When I add product <productName> to Cart
	@When("^I add product (.+) to Cart$")
	public void I_Add_Product_to_Cart(String productName) {

		List<WebElement> productList = productCatalog.getProductList();

		productCatalog.addProductToCart(productName);

	}

	// And Checkout <productName> and sbumit the order
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_ProductName_and_Submit_Order(String productName) {
		CartPage cartPage = productCatalog.goToCartPage();
		// Thread.sleep(3000);

		// Check to see if desired product (productName) is in the cart
		Boolean existInCart = cartPage.verifyProudctDisplay(productName);

		Assert.assertTrue(existInCart);

		CheckoutPage checkoutPage = cartPage.goToCheckout();

		checkoutPage.selectCountry("india");

		confirmPage = checkoutPage.submitOrder();
	}

	// Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		String confirmationMessage = confirmPage.getSuccessMessage();

		// Verify Thank you text on confirmation page
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase(string));

		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void error_message_is_displayed(String message) {
		Assert.assertEquals(message, loginObj.getErrorMessage());
		driver.close();
	}
	
}
