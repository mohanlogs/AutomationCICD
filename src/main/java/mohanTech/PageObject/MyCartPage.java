package mohanTech.PageObject;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mohanTech.AbstractComponent.AbstractComponent;

public class MyCartPage extends AbstractComponent {
	WebDriver driver;
	//WebElement login =driver.findElement(By.id("userEmail")).sendKeys("monsun@gmail.com");;
	//driver.findElement(By.id("userPassword")).sendKeys("Pass@1234");
	//driver.findElement(By.id("login")).click();	

	public MyCartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
		@FindBy(css=".cartSection h3")
		List<WebElement> cartProduct;
		@FindBy(css=".totalRow button")
		WebElement checkoutbutton;
		
		
		
		
		public Boolean cartProductsMatch(String productName) {
			boolean match = cartProduct.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
			return match;
		}
		
		public PaymentPage movetocheckout(WebDriver driver) {
			Actions act = new Actions(driver);
			act.moveToElement(driver.findElement(By.cssSelector(".totalRow button"))).build().perform();
			checkoutbutton.click();
			PaymentPage payment = new PaymentPage(driver);
			return payment;
		}
		

		
		
	}
	
	
	



