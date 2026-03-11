package LearnSeleniumFramework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

import Selenium.PageObject.LoginPage;

public class StandAloneTest {

	public static void main(String[] args) {

		String productName = "iphone 13 pro";

		// invoke Chrome driver
		WebDriverManager.chromedriver().setup();

		// Create object for Chrome Driver
		WebDriver driver = new ChromeDriver();

		// Maximize the window
		driver.manage().window().maximize();

		// Add an implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Navigate to URL - https://rahulshettyacademy.com/client
		driver.get("https://rahulshettyacademy.com/client");

		// LoginPage object
		LoginPage loginObj = new LoginPage(driver);

		// Enter email text field
		driver.findElement(By.id("userEmail")).sendKeys("phoboi1@gmail.com");

		// Enter password
		driver.findElement(By.id("userPassword")).sendKeys("Manster1");

		// Click Login button
		driver.findElement(By.id("login")).click();

		// Create an explicit wait
		WebDriverWait exWait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Wait until a product is visible on the page
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		// Find the products and store them into a list
		List<WebElement> productList = driver.findElements(By.cssSelector(".mb-3"));

		// Find the product iphone 13 pro and store it into a WebElement
		WebElement desiredProd1 = productList.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("iphone 13 pro"))
				.findFirst().orElse(null);

		// Add the iphone 13 pro into cart
		desiredProd1.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// Explicit wait for toast message
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// Explicit wait for circle loading animation
		// exWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-tns-c31-1")));
		exWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-tns-c31-1"))));

		// Add item QWERTY into cart
		WebElement desiredProd2 = productList.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("qwerty"))
				.findFirst().orElse(null);

		desiredProd2.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// Explicit wait for toast message
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// Explicit wait for circle loading animation
		exWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-tns-c31-1"))));

		// Click add to cart
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		// Grab a list of item(s) in cart
		List<WebElement> myCart = driver.findElements(By.cssSelector(".cartSection h3"));

		// Apply stream onto myCart and check if iphone 13 pro is in myCart
		// myCart.stream().filter(cartProduct ->
		// cartProduct.getText().equalsIgnoreCase(productName));
		Boolean existInCart = myCart.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(existInCart);

		// Move element until it is on the Checkout button
		WebElement element = driver.findElement(By.cssSelector(".totalRow button"));

		Actions actions = new Actions(driver);

		// Click Checkout button
		actions.moveToElement(element).click().perform();

		// Click on Checkout button
		// driver.findElement(By.cssSelector(".totalRow button")).click();

		// Type in Select Country textbox and click on Country name
		actions.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build()
				.perform();

		// Explicit wait to wait for options to display for Country as we type in it
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

		// Click on India
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();

		// Click on Place Order
		driver.findElement(By.cssSelector(".action__submit")).click();

		// Verify Thank you text on confirmation page
		String confirmationMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();

		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));

		// Close browser
		driver.close();
	}

}
