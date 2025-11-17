package mohanTech.PageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mohanTech.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id ="userEmail")
	WebElement userEmail;
	@FindBy(id= "userPassword")
	WebElement userPassword;
	@FindBy(id="login")
	WebElement loginSubmit;
	@FindBy(css=".toast-error")
	WebElement errormessage;
	
	public ProductCatalouge loginSubmit(String email, String password) throws InterruptedException {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		loginSubmit.click();
		ProductCatalouge productcatalouge = new ProductCatalouge(driver);
		return productcatalouge;
	}
	
	public void launchPage() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	public String getErrorMessage() {
		waitForWebElementtoAppear(errormessage);
		return errormessage.getText();
		
	}
	
}


