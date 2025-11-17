package mohanTech.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import mohanTech.PageObject.MyCartPage;
import mohanTech.PageObject.ProductCatalouge;
import mohanTech.TestComponents.BaseTests;
import mohanTech.TestComponents.RetryTests;

public class ErrorValidationsTest extends BaseTests {
	
	@Test
	(groups= {"loginerrorvalidation"},retryAnalyzer=RetryTests.class)
	public void loginerror() throws IOException, InterruptedException {
		//String productName = "ZARA COAT 3";
		//Landing page &Product catalouge page
		landingPage.loginSubmit("monsuns@gmail.com", "Pass@1234");
		landingPage.getErrorMessage();
		System.out.println(landingPage.getErrorMessage());
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}
	@Test
	public void producterrorvalidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalouge productcatalouge = landingPage.loginSubmit("monsun@gmail.com", "Pass@1234");
		productcatalouge.getProductByName(productName);
		productcatalouge.addProductToCart(productName);
		MyCartPage mycartpage =productcatalouge.addtocarticon();
		boolean match =mycartpage.cartProductsMatch("ZARA COAT 33");
		Assert.assertFalse(match);
		
	}
}


