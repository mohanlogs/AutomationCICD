package mohanTech.TestComponents;

	
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import mohanTech.PageObject.LandingPage;
import mohanTech.resources.ExtentReporterNG;

public class BaseTestsCopy {
	public WebDriver driver;
	public LandingPage landingPage;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ExtentTest test;

	public WebDriver InditializeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//main//java//mohanTech//resources//GlobalData.properties");
		prop.load(fis);
		
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");

		if (browserName.contains("chrome")) {
			
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless")) 
			{
			options.addArguments("headless");
			}
//			  
			driver = new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440,900));// full screen for chrome headless
			System.out.println(driver.manage().window().getSize());
			System.out.println("Browser name = " + browserName);
		} else if (browserName.contains("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			System.setProperty("webdriver.gecko.driver", "/Users/Dell/Documents/geckodriver-v0.34.0-win64/geckodriver.exe");
			
				if(browserName.contains("headless")) {
				options.addArguments("--headless");
				options.addArguments("--width=1920");
				options.addArguments("--height=1080");
			}
			driver = new FirefoxDriver(options);
			
			//driver.manage().window().setSize(new Dimension(1920,1080));// full screen for chrome headless
			System.out.println(driver.manage().window().getSize());
			System.out.println("Browser name = " + browserName);
		} else if (browserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "/Users/Dell/Documents/edgedriver_win64/msedgedriver.exe");
			 driver = new EdgeDriver();

		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		return driver;
	}

	public List<HashMap<String, String>> getJsonDatatoMap(String filePath) throws IOException {

		// Read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

		// String to hasmap- JAcksonDatabind

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;
	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFileToDirectory(source, file);
		 return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		
		    
		}

		
	

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchapplication() throws IOException {
		driver = InditializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.launchPage();
		return landingPage;

	}

	@AfterMethod(alwaysRun = true)
	public void teardown() {
		driver.close();

	}

}
