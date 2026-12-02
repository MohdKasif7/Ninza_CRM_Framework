package object_repository;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

//	Initilization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

//	Declare
	@FindBy(id = "username")
	private WebElement username;

	
	@FindBy(id = "inputPassword")
	private WebElement password;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public void login(String un, String pwd) {
		username.sendKeys(un);
		password.sendKeys(pwd + Keys.ENTER);
	}

}
