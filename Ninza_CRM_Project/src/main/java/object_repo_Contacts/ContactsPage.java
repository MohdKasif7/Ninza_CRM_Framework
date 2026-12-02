package object_repo_Contacts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

//	Initialization
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "organizationName")
	private WebElement OrgName;

	public WebElement getOrgName() {
		return OrgName;
	}

	@FindBy(name = "title")
	private WebElement title;

	public WebElement getTitle() {
		return title;
	}

	@FindBy(name = "officePhone")
	private WebElement officePhone;

	public WebElement getOfficePhone() {
		return officePhone;
	}

	@FindBy(name = "department")
	private WebElement department;

	public WebElement getDepartment() {
		return department;
	}

	@FindBy(name = "contactName")
	private WebElement contactName;

	public WebElement getContactName() {
		return contactName;
	}

	@FindBy(name = "mobile")
	private WebElement mobile;

	public WebElement getMobile() {
		return mobile;
	}

	@FindBy(name = "email")
	private WebElement email;

	public WebElement getEmail() {
		return email;
	}

	
	
	@FindBy(css = "svg[data-icon='plus']")
	private WebElement PlusIcon;
	
	public WebElement getPlusIcon() {
		return PlusIcon;
		
	}
	
	
	
}
