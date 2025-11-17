package mohanTech.PageObject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mohanTech.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
							
		}
	@FindBy(css=".hero-primary")
	WebElement thankyoumsg;
	
	public String confirmorder () {
		//OrderConfirmation page
				String confmsg = thankyoumsg.getText();
				System.out.println(confmsg);
				return confmsg ; 
		
	}
		
	
		
	}
	
	
	



