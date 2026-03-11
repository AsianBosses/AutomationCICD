package Selenium.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Selenium.PageObject.CartPage;
import Selenium.PageObject.OrderPage;

public class AbstractComponent {

	WebDriver driver;

	// Find the cart header
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;

	// Find the ORDERS link in header
	@FindBy(css = "[routerlink*='myorders']")
	WebElement ordersHeader;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void waitForElementToAppear(By findBy) {
		// Create an explicit wait
		WebDriverWait exWait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Wait until a product is visible on the page
		exWait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitForElementToDisappear(WebElement findBy) {
		// Create an explicit wait
		WebDriverWait exWait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Wait until a product disappears on the page
		exWait.until(ExpectedConditions.invisibilityOf(findBy));
	}

	public void waitForWebElement(WebElement findBy) {
		// Create an explicit wait
		WebDriverWait exWait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Wait until a product is visible on the page
		exWait.until(ExpectedConditions.visibilityOf(findBy));
	}

	// click go to cart
	public CartPage goToCartPage() {
		cartHeader.click();

		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}

	// click go to ORDERS
	public OrderPage goToOrdersPage() {
		ordersHeader.click();

		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}

}
