package object_repo_Opportunity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class OpportunityPage  {

	public OpportunityPage(WebDriver driver) {
     PageFactory.initElements(driver,this);
	}
	

//	Declare
	@FindBy(name = "opportunityName")
	private WebElement OpportunityName;
	
	public WebElement getOpportunityName() {
		return OpportunityName;
	}
	
	
	
	@FindBy(name = "amount")
	private WebElement amount;
	
	public WebElement getAmount() {
		return amount;
	}
	
	
	
	@FindBy(name = "businessType")
	private WebElement businessType;
	
	public WebElement getBusinessType() {
		return businessType;
	}
	
	
	
	@FindBy(name = "nextStep")
	private WebElement nextStep;
	
	public WebElement getNextStep() {
		return nextStep;
	}
	
	
	@FindBy(name = "salesStage")
	private WebElement salesStage;
	
	public WebElement getSalesStage() {
		return salesStage;
	}
	
	
	
	@FindBy(css = "svg[data-icon='plus']")
	private WebElement PlusIcon;
	
	public WebElement getPlusIcon() {
		return PlusIcon;
	}
	
	
	
	
	
	
	
	
	
}
