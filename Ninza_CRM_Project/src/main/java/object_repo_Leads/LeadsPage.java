package object_repo_Leads;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadsPage {

	public LeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(name = "name")
	private WebElement LeadName;

	public WebElement getLeadName() {
		return LeadName;
	}

	
	@FindBy(name = "company")
	private WebElement company;

	public WebElement getCompany() {
		return company;
	}

	
	@FindBy(name = "leadSource")
	private WebElement leadSource;

	public WebElement getLeadSource() {
		return leadSource;
	}
	
	
	@FindBy(name = "industry")
	private WebElement industry;

	public WebElement getIndustry() {
		return industry;
	}
	
	
	@FindBy(name = "annualRevenue")
	private WebElement annualRevenue;

	public WebElement getAnnualRevenue() {
		return annualRevenue;
	}
	
	
	
	@FindBy(name = "noOfEmployees")
	private WebElement noOfEmployees;

	public WebElement getNoOfEmployees() {
		return noOfEmployees;
	}
	
	
	@FindBy(name = "phone")
	private WebElement phone;

	public WebElement getPhone() {
		return phone;
	}
	
	
	@FindBy(name = "email")
	private WebElement email;

	public WebElement getEmail() {
		return email;
	}
	
	@FindBy(name = "secondaryEmail")
	private WebElement secondaryEmail;

	public WebElement getSecondaryEmail() {
		return secondaryEmail;
	}
	
	@FindBy(name = "leadStatus")
	private WebElement leadStatus;

	public WebElement getLeadStatus() {
		return leadStatus;
	}
	
	
	@FindBy(css = "svg[data-icon='plus']")
	private WebElement PlusIcon;

	public WebElement getPlusIcon() {
		return PlusIcon;
	}
}
