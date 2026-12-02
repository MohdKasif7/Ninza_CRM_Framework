package object_repo_Campaigns;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {

//	Initialization
	public CampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

//	Declare
	@FindBy(name = "campaignName")
	private WebElement campaignName;

	public WebElement getcampaignName() {
		return campaignName;
	}

	@FindBy(name = "targetSize")
	private WebElement targetSize;

	public WebElement getTargetSize() {
		return targetSize;
	}

	@FindBy(css = "button[type='submit']")
	private WebElement Submit;

	public WebElement getSubmit() {
		return Submit;
	}

	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement Logout;

	public WebElement getLogout() {
		return Logout;
	}

}
