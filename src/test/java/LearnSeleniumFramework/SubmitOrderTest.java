package LearnSeleniumFramework;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.PageObject.CartPage;
import Selenium.PageObject.CheckoutPage;
import Selenium.PageObject.ConfirmationPage;
import Selenium.PageObject.OrderPage;
import Selenium.PageObject.ProductCatalog;
import TestComponent.BaseTest;

public class SubmitOrderTest extends BaseTest {

	private String productName = "iphone 13 pro";
	private String productTwo = "QWERTY";

	@Test(dataProvider = "getData", groups = { "purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		// Login to application
		ProductCatalog productCatalog = loginObj.loginApplication(input.get("email"), input.get("password"));

		// Get a list of products
		List<WebElement> productList = productCatalog.getProductList();

		productCatalog.addProductToCart(input.get("productName"));

		// Add item QWERTY into cart
		// productCatalog.addProductToCart(productTwo);

		// Click add to cart
		CartPage cartPage = productCatalog.goToCartPage();

		Thread.sleep(3000);

		// Check to see if desired product (productName) is in the cart
		Boolean existInCart = cartPage.verifyProudctDisplay(input.get(productName));

		Assert.assertTrue(existInCart);

		CheckoutPage checkoutPage = cartPage.goToCheckout();

		checkoutPage.selectCountry("india");

		ConfirmationPage confirmPage = checkoutPage.submitOrder();

		String confirmationMessage = confirmPage.getSuccessMessage();

		// Verify Thank you text on confirmation page
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	// Verify if iphone 13 pro is displaying in orders page
	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalog productCatalog = loginObj.loginApplication("phoboi1@gmail.com", "Manster1");
		OrderPage orderPg = productCatalog.goToOrdersPage();
		Assert.assertTrue(orderPg.verifyOrderDisplay(productName));
	}

	@DataProvider
	public Object[][] getData() throws IOException {

		String filePath = "C:\\Users\\Cuong Dinh\\eclipse-workspace\\SeleniumFrameworkDesign1\\src\\test\\java\\Data\\PurchaseOrder.json";

		List<HashMap<String, String>> data = getJsonDataToMap(filePath);

		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
}
