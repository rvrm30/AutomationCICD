package framework.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import framework.AbstractComponents.AbstractComponent;


public class CartPage extends AbstractComponent{
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Page Factory
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartproductTitles;
	
	public Boolean verifyProductDisplay(String productName)
	{Boolean match=cartproductTitles.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public CheckoutPage  goToCheckout()
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
		waitForWebElementToAppear(checkoutEle);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutEle);
		return new CheckoutPage(driver);
		
	
	}
	

}
