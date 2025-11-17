package mohanTech.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import mohanTech.AbstractComponent.AbstractComponent;

public class PaymentPage extends AbstractComponent {
	WebDriver driver;
	

	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
		
	@FindBy (xpath="//div[normalize-space()='Credit Card Number']//input")
	WebElement cctext;
	@FindBy (xpath="//select[@class='input ddl'][1]")
	WebElement ccfromdateclick;
	@FindBy (xpath="//select[@class='input ddl'][1]//option[normalize-space()='12']")
	WebElement ccfromdateselect;
	@FindBy (xpath="//select[@class='input ddl'][2]")
	WebElement cctodateclick;
	@FindBy (xpath="//select[@class='input ddl'][2]//option[normalize-space()='31']")
	WebElement cctodateselect;
	@FindBy (xpath="//div[normalize-space()='Name on Card']//input")
	WebElement nameoncard;
	@FindBy (xpath="//div[@class='user__name mt-5']//input[@placeholder='Select Country']")
	WebElement countryregex;
	@FindBy(xpath="//button//span[normalize-space=contains(.,'India')]/preceding::span[1]")
	WebElement countryselection;
	@FindBy(css=".btnn")
	WebElement placeorder;
	
	By taresults = By.cssSelector(".ta-results");
	
	
			public void inputcc(String ccinput) {
				cctext.clear();
				cctext.sendKeys(ccinput);
			}
			
	
			public void inputdate() {
				
				ccfromdateclick.click();
				ccfromdateselect.click();
				cctodateclick.click();
				WebElement dropdown = driver.findElement(By.xpath("(//select[@class='input ddl'])[2]"));
				Actions act = new Actions(driver);
				act.scrollToElement(dropdown).perform();
				cctodateselect.click();
			}
			
			

		    
			public void nameoncc (String ccinput) {
				
				nameoncard.sendKeys(ccinput);
			}
			
			public void selectcountry (String country) {
				
				countryregex.sendKeys(country);
				waitForElementtoAppear(taresults);
				countryselection.click();
				
			}
			
			public CartPage submitpayment () {
				Actions act = new Actions(driver);
				act.moveToElement(driver.findElement(By.cssSelector(".btnn"))).build().perform();
				placeorder.click();
				CartPage orderconfirm = new CartPage(driver);
				return orderconfirm;
			}
		
		
	}
	
	
	



