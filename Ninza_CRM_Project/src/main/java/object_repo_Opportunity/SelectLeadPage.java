package object_repo_Opportunity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectLeadPage {

//	Initialization
	public SelectLeadPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	
	
	
	
//	Declare
	@FindBy(id = "search-criteria")
	private WebElement searchcriteria;
	
	public WebElement getsearchcriteria() {
		return searchcriteria;
	}
	
	
	
	@FindBy(id = "search-input")
	private WebElement searchinput;
	
	public WebElement getsearchinput() {
		return searchinput;
	}
	
	
	
	
	
	
	
}
