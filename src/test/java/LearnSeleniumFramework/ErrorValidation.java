package LearnSeleniumFramework;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Selenium.PageObject.CartPage;
import Selenium.PageObject.ProductCatalog;
import TestComponent.BaseTest;

public class ErrorValidation extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = TestComponent.Retry.class)
	public void LoginErrorValidation() throws IOException {

		loginObj.loginApplication("VERYFAKEEMAILLOL@GMAIL.com", "FakePaslkdjf;laskjdfW");

		System.out.println("ErrorValidation.java - submitOrder() METHOD");
		Assert.assertEquals("Incorrect email or password.", loginObj.getErrorMessage());
	}

	@Test
	public void productValidation() throws IOException {

		String productName = "iphone 13 pro";
		
		// Login to application
		ProductCatalog productCatalog = loginObj.loginApplication("phoboi1@gmail.com", "Manster1");

		// Get a list of products
		List<WebElement> productList = productCatalog.getProductList();

		productCatalog.addProductToCart(productName); // productName comes from String above

		// Add item QWERTY into cart
		// productCatalog.addProductToCart(productTwo);

		// Click add to cart
		CartPage cartPage = productCatalog.goToCartPage();

		// Check to see if desired product (productName) is in the cart
		Boolean existInCart = cartPage.verifyProudctDisplay("iphone X prod");

		Assert.assertFalse(existInCart);

	}
}
