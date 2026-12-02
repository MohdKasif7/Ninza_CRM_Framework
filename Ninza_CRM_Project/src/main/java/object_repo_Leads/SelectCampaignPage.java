package object_repo_Leads;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectCampaignPage {

	public SelectCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "search-criteria")
	private WebElement searchcriteria;

	public WebElement getSearchCriteria() {
		return searchcriteria;
	}

	@FindBy(id = "search-input")
	private WebElement searchinput;

	public WebElement getSearchInput() {
		return searchinput;
	}

	
	@FindBy(xpath = "//button[text()='Select']")
	private WebElement SelectButton;
	
	public WebElement getSelectButton() {
		return SelectButton;
	}
	
	
	
}
