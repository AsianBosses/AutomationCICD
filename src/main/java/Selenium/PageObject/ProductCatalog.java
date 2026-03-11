package Selenium.PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent {

	WebDriver driver;

	public ProductCatalog(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// List<WebElement> productList = driver.findElements(By.cssSelector(".mb-3"));

	// Finding list of elements
	@FindBy(css = ".mb-3")
	List<WebElement> productList;

	// Finding the spinning animation
	@FindBy(css = ".ng-tns-c31-1")
	WebElement circleAnimation;

	// Get list of product
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");

	// Return a list of products
	public List<WebElement> getProductList() {

		// Wait for products to appear
		waitForElementToAppear(productsBy);

		// return a list of products
		return this.productList;
	}

	// From the List of products, return the selected (desired) product
	public WebElement getProductByName(String productName) {
		WebElement desiredProd = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("iphone 13 pro"))
				.findFirst().orElse(null);

		return desiredProd;
	}

	// Take the desired product and add it to cart
	public void addProductToCart(String productName) {
		WebElement prod = getProductByName(productName);

		prod.findElement(addToCart).click();

		// wait for animations
		waitForElementToAppear(toastMessage);

		// wait for circle animation to diasspear
		waitForElementToDisappear(circleAnimation);
	}

}
