package mohanTech.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import mohanTech.PageObject.CartPage;
import mohanTech.PageObject.MyCartPage;
import mohanTech.PageObject.OrderPage;
import mohanTech.PageObject.PaymentPage;
import mohanTech.PageObject.ProductCatalouge;
import mohanTech.TestComponents.BaseTests;

public class SubmitOrder extends BaseTests {
	//String productName = "ZARA COAT 3";
	@Test(dataProvider="getData", groups="purchase")
	public void submitorder(HashMap<String,String>input) throws IOException, InterruptedException {
		//Landing page &Product catalouge page 
		ProductCatalouge productcatalouge = landingPage.loginSubmit(input.get("email"),input.get("password"));
		productcatalouge.getProductList();
		productcatalouge.getProductByName(input.get("productName"));
		productcatalouge.addProductToCart(input.get("productName"));
		MyCartPage mycartpage =productcatalouge.addtocarticon();
		//My Cart page
		boolean match =mycartpage.cartProductsMatch(input.get("productName"));
		Assert.assertTrue(match);
		PaymentPage payment = mycartpage.movetocheckout(driver);
		// Payment page
		payment.inputcc("1234 5678 9012 3456");
		payment.inputdate();
		payment.nameoncc("Mittu");
		payment.selectcountry("Ind");
		CartPage orderconfirm =payment.submitpayment();
		//OrderConfirmation page
		//orderconfirm.confirmorder();
		//Order CICD
		Assert.assertTrue(orderconfirm.confirmorder().equalsIgnoreCase("Thankyou for the order."));
		
		
	}

	@Test
	(dependsOnMethods= {"submitorder"})
	public void orderconformation () throws InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalouge productcatalouge = landingPage.loginSubmit("monsun@gmail.com", "Pass@1234");
		OrderPage orderpage =productcatalouge.orderPageicon();
		Assert.assertTrue(orderpage.orderProductsMatch(productName));
	}
	
	@DataProvider
	public Object [] [] getData() throws IOException
	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "monsun@gmail.com" );
//		map.put("password", "Pass@1234");
//		map.put("productName", "ZARA COAT 3");
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "monsun1@gmail.com" );
//		map1.put("password", "Pass@1234");
//		map1.put("productName", "ADIDAS ORIGINAL");
		
		//return new Object[][] {{"onsun@gmail.com","Pass@1234","ZARA COAT 3"},{"monsun1@gmail.com","Pass@1234","ADIDAS ORIGINAL"}};
		List<HashMap<String, String>> data =getJsonDatatoMap(System.getProperty("user.dir")+"//src//test//java//mohanTech//Data//SubmitOrder.json");
		//return new Object[][] {{map},{map1}};
		return new Object[][] {{data.get(0)},{data.get(1)}};
		}
	

	
//	@DataProvider
//	public Object [][] getData(){
//		return new Object[][] {{".monsun@gmail.com","Pass@1234","ZARA COAT 3"},{"monsun1@gmail.com","Pass@1234","ADIDAS ORIGINAL"}};
//	}
	
	

}


