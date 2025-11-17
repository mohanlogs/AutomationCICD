package mohanTech.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import mohanTech.PageObject.MyCartPage;
import mohanTech.PageObject.OrderPage;

public class AbstractComponent {
	
	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		
	}
	@FindBy(css = "[routerlink*='cart']")
	WebElement addtocartrouter;
	@FindBy(css="[routerlink*='/dashboard/myorders']")
	WebElement ordericon;
	
	
	public void waitForElementtoAppear(By FindBy) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	
	public void waitForWebElementtoAppear(WebElement FindBy) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
	
	public void waitForElementtoDisappear(By FindBy) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(FindBy));
	}
	

	public MyCartPage addtocarticon () {
		
		addtocartrouter.click();
		MyCartPage mycartpage = new MyCartPage(driver);
		return mycartpage;
	}
	
	public OrderPage orderPageicon () {
		
		ordericon.click();
		OrderPage myorderpage = new OrderPage(driver);
		return myorderpage;
	}

}


