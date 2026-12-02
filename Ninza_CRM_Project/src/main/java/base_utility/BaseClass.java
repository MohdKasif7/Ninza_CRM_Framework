package base_utility;

import java.io.IOException;
import java.time.Duration;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import generic_utility.FileUtility;
import object_repository.HomePage;
import object_repository.LoginPage;

public class BaseClass {

	public static WebDriver driver = null;

	@BeforeClass
	public void SetUP() throws IOException, ParseException {
//	Browser Opening
		String Browser = FileUtility.getDataFromJsonFile("bro");
		String Url = FileUtility.getDataFromJsonFile("url");

		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(Url);
		Reporter.log("Browser Opened.", true);

	}

	@BeforeMethod
	public void Login() throws IOException, ParseException {
//	Login Browser	

		String Username = FileUtility.getDataFromJsonFile("un");
		String Password = FileUtility.getDataFromJsonFile("pwd");

		LoginPage lp = new LoginPage(driver);
		lp.login(Username, Password);
		Reporter.log("Login Successful.", true);
	}

	@AfterMethod
	public void Logout() throws InterruptedException {
//	Logout Browser
		HomePage hp = new HomePage(driver);
		Thread.sleep(1000);
		hp.geticon().click();
		hp.getLogout().click();
		Reporter.log("Logout Successful.", true);

	}

	@AfterClass
	public void TearDown() {
//	Browser Closing	
		driver.quit();
		Reporter.log("Browser Closed.", true);
	}

}
