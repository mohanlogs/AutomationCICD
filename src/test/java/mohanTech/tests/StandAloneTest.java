package mohanTech.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		int i =0;
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("monsun@gmail.com");;
		driver.findElement(By.id("userPassword")).sendKeys("Pass@1234");
		driver.findElement(By.id("login")).click();	
		List<WebElement> products =driver.findElements(By.cssSelector(".mb-3"));
		WebElement selectedprod = products.stream().filter(product->product.findElement(By.tagName("h5")).
				getText().equals(productName)).findFirst().orElse(null);
		selectedprod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));
		//wait.un toast-container ".ng-animating"
		//Thread.sleep(5000);
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List<WebElement> cartProduct = driver.findElements(By.cssSelector(".cartSection h3"));
//		cartProduct.stream().filter(cp->cp.getText().equalsIgnoreCase(productName));
//		Assert.assertTrue(true);
		boolean match = cartProduct.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		Actions act = new Actions(driver);
		//driver.findElement(By.xpath("//div[@class='subtotal cf ng-star-inserted']/ul/li/button[@class='btn btn-primary']")).click();
		act.moveToElement(driver.findElement(By.cssSelector(".totalRow button"))).build().perform();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".totalRow button")));
		//Thread.sleep(5000);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.xpath("//div[normalize-space()='Credit Card Number']//input")).clear();
		driver.findElement(By.xpath("//div[normalize-space()='Credit Card Number']//input")).sendKeys("1234 5678 9012 3456");
		driver.findElement(By.xpath("//select[@class='input ddl'][1]")).click();
		driver.findElement(By.xpath("//select[@class='input ddl'][1]//option[normalize-space()='12']")).click();
		driver.findElement(By.xpath("//select[@class='input ddl'][2]")).click();
		WebElement dropdown = driver.findElement(By.xpath("(//select[@class='input ddl'])[2]"));
		act.scrollToElement(dropdown).perform();
		driver.findElement(By.xpath("//select[@class='input ddl'][2]//option[normalize-space()='31']")).click();
		driver.findElement(By.xpath("//div[normalize-space()='Name on Card']//input")).sendKeys("Mittu");
		driver.findElement(By.xpath("//div[@class='user__name mt-5']//input[@placeholder='Select Country']")).sendKeys("Ind");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button//span[normalize-space=contains(.,'India')]/preceding::span[1]")).click();
		act.moveToElement(driver.findElement(By.cssSelector(".btnn"))).build().perform();
		driver.findElement(By.cssSelector(".btnn")).click();
		String confmsg = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confmsg.equalsIgnoreCase("Thankyou for the order."));
		//driver.close();

		////select[@class='input ddl'][1]//option[normalize-space()='12']
	}

}


