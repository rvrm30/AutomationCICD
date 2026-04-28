package PracticeFramework.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import PracticeFramework.TestComponents.BaseTest;
import framework.pageobjects.CartPage;
import framework.pageobjects.CheckoutPage;
import framework.pageobjects.LandingPage;
import framework.pageobjects.ProductCatalogue;
import framework.pageobjects.confirmationpage;
import io.github.bonigarcia.wdm.WebDriverManager;


public class SubmitOrderTest extends BaseTest{
	
	@Test
	public void submitOrder() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
       String productName="ZARA COAT 3";
       String anotherproductName="iphone 13 pro";

		LandingPage landingpage= launchApplication();
		ProductCatalogue productcatalogue=landingpage.loginApplication("rvrm30@gmail.com", "Test@1234");
	
		List<WebElement> products=productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);
		productcatalogue.addProductToCart(anotherproductName);
		CartPage cartpage=productcatalogue.goToCartPage();
        
		Boolean match=cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartpage.goToCheckout();
        checkoutPage.selectCountry("india");
		confirmationpage confirmationPage = checkoutPage.submitOrder();
		String confirmationMessage=confirmationPage.verifyConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));
	
		Assert.assertTrue(false, confirmationMessage);
		
		
		
	}

}
