package mohanTech.PageObject;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mohanTech.AbstractComponent.AbstractComponent;

public class ProductCatalouge extends AbstractComponent {
	WebDriver driver;

	public ProductCatalouge(WebDriver driver)  {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".mb-3")
	List <WebElement> products;
	
	
	
	By productsBy = By.cssSelector(".mb-3");
	By addtoCart = By.cssSelector(".card-body button:last-of-type");
	By animator =By.cssSelector(".ng-animating");
	By toast = By.cssSelector("#toast-container");
	
	
	
	public List<WebElement> getProductList() {
		
		waitForElementtoAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName (String productName) {
		
	WebElement selectedprod = getProductList().stream().filter(product->product.findElement(By.tagName("h5")).
	getText().equals(productName)).findFirst().orElse(null);
	return selectedprod;
	}
	
	public void addProductToCart(String productName) throws InterruptedException {
		WebElement prod = getProductByName(productName);
		prod.findElement(addtoCart).click();
		waitForElementtoAppear(toast);
		//waitForElementtoDisappear(animator);
		Thread.sleep(3000);
		
	
	}
	

	
}


