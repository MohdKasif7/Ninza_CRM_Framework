package object_repo_Contacts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectCampaignPage {

//	Initilization
	public SelectCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	
//	Declaration
	
	@FindBy(id = "search-input")
	private WebElement SearchCampaign;
	
	public WebElement getSearchCampaign() {
		return SearchCampaign;
	}
	
	
	
	
	
	@FindBy(xpath = "//button[text()='Select']")
	private WebElement SelectBtn;

	public WebElement getSelectBtn() {
	    return SelectBtn;
	}
	
	
	@FindBy(id = "search-criteria")
	private WebElement CampnName;

	public WebElement getCampName() {
	    return CampnName;
	}
	
	
	
	
	
	
	
	
	
}
