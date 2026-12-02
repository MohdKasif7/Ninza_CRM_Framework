package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	// initilzation
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
//	Campaigns
	@FindBy(linkText = "Campaigns")
	private WebElement Campaign;

	public WebElement getCampaign() {
		return Campaign;
	}

	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement CreateCampaign;

	public WebElement getCreateCampaign() {
		return CreateCampaign;
	}
	
	
	
	
//  Contacts
	@FindBy(linkText = "Contacts")
	private WebElement Contacts;
	
	public WebElement getContacts() {
		return Contacts;
	}

	@FindBy(xpath = "//span[text()='Create Contact']")
	private WebElement CreateContacts;

	public WebElement getCreateContacts() {
		return CreateContacts;
	}
	
	@FindBy(xpath = "//button[text()='✖︎']")
	private WebElement x;

	public WebElement getx() {
		return x;
	}

	
	
//	Leads
	@FindBy(linkText = "Leads")
	private WebElement Leads;

	public WebElement getLeads() {
		return Leads;
	}

	@FindBy(xpath = "//span[text()='Create Lead']")
	private WebElement CreateLead;

	public WebElement getCreatLead() {
		return CreateLead;
	}

	
	
//	 Opportunities
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunities;

	public WebElement getOpportunities() {
	    return Opportunities;
	}

	@FindBy(xpath = "//span[text()='Create Opportunity']")
	private WebElement CreateOpportunity;

	public WebElement getCreateOpportunity() {
	    return CreateOpportunity;
	}
	
	
	
//	Products
	@FindBy(linkText = "Products")
	private WebElement Products;
	
	public WebElement getProducts() {
		return Products;
	}
	
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement AddProducts;
	
	public WebElement getAddProduct() {
		return AddProducts;
	}
	
	
	
	
	
	
	
	
//	Logout
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement icon;

	public WebElement geticon() {
		return icon;
	}

	@FindBy(css = "div[class='dropdown-item logout']")
	private WebElement Logout;

	public WebElement getLogout() {
		return Logout;
	}
}
