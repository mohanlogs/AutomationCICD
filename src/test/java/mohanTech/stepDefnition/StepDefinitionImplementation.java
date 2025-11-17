package mohanTech.stepDefnition;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mohanTech.PageObject.CartPage;
import mohanTech.PageObject.LandingPage;
import mohanTech.PageObject.MyCartPage;
import mohanTech.PageObject.PaymentPage;
import mohanTech.PageObject.ProductCatalouge;
import mohanTech.TestComponents.BaseTests;

public class StepDefinitionImplementation extends BaseTests {
	
	public LandingPage landingpage;
	public ProductCatalouge productcatalouge;
	public PaymentPage payment;
	public MyCartPage mycartpage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingPage = launchapplication();
	}

	
	@Given ("^Logged in with username (.+) and (.+)$")
	public void logged_in_with_username_and_password (String username, String password) throws InterruptedException {
		productcatalouge = landingPage.loginSubmit(username, password);
	}
	@When ("^I added product (.+) to cart$")
	public void added_product_to_cart (String productName) throws InterruptedException {
		productcatalouge.getProductList();
		productcatalouge.getProductByName(productName);
		productcatalouge.addProductToCart(productName);	
	}
	@And ("^Checkout (.+) and submit the order$")
	public void Checkout_product_and_submit_the_order (String productName) {
		MyCartPage mycartpage =productcatalouge.addtocarticon();
		boolean match =mycartpage.cartProductsMatch(productName);
		Assert.assertTrue(match);
		payment = mycartpage.movetocheckout(driver);
	}
	
	@Then ("{string} message is displayed on confirmation page")
	public void message_is_displayed_on_confirmation_page(String string) {
		
		payment.inputcc("1234 5678 9012 3456");
		payment.inputdate();
		payment.nameoncc("Mittu");
		payment.selectcountry("Ind");
		CartPage orderconfirm =payment.submitpayment();
		Assert.assertTrue(orderconfirm.confirmorder().equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}
	@Then("{string} message is displayed")
	public void message_is_displayed(String string) {
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		driver.close();
	}
	
}


