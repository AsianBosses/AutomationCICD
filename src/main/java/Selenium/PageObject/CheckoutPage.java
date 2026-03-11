package Selenium.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Selenium.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Select Country textbox
	@FindBy(css = "[placeholder='Select Country']")
	private WebElement selectCountry;

	// Place Order button
	@FindBy(css = ".action__submit")
	private WebElement placeOrderBtn;

	// Selecting "india" after we type in the Select Country textbox
	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	private WebElement selectedCountry;

	private By selectItem = By.cssSelector(".ta-results");

	public void selectCountry(String countryName) {
		Actions actions = new Actions(driver);

		// Type in Select Country textbox and click on Country name
		actions.sendKeys(selectCountry, countryName).build().perform();

		// Wait for options to display for Country as we type in it

		waitForElementToAppear(selectItem);

		// Click on India
		selectedCountry.click();
	}

	public ConfirmationPage submitOrder() {
		placeOrderBtn.click();
		ConfirmationPage confirmPage = new ConfirmationPage(driver);
		return confirmPage;
	}

}
