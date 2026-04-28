package PracticeFramework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import PracticeFramework.TestComponents.BaseTest;
import framework.pageobjects.LandingPage;
import framework.pageobjects.ProductCatalogue;

public class ErrorValidations extends BaseTest{
	
	@Test
	
    public void submitOrder()
    {

		
			ProductCatalogue productcatalogue=landingpage.loginApplication("rvrm30@gmail.com", "Test4");
			Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
    }
}
