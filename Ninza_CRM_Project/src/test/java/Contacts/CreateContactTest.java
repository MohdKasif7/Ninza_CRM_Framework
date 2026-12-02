package Contacts;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import object_repo_Campaigns.CampaignPage;
import object_repo_Contacts.ContactsPage;
import object_repo_Contacts.SelectCampaignPage;
import object_repository.HomePage;

public class CreateContactTest extends BaseClass {

	@Test
	public void ContactTest() throws EncryptedDocumentException, IOException {

		String CampaignName = FileUtility.getDataFromExcelFile("Campaign", 5, 1) + JavaUtility.generateRandomNumber();
		String TargetSize = FileUtility.getDataFromExcelFile("Campaign", 7, 4);

		
		String OrgName = FileUtility.getDataFromExcelFile("Contact", 9, 0) + JavaUtility.generateRandomNumber();
		String Title = FileUtility.getDataFromExcelFile("contact", 9, 1);
		String Department = FileUtility.getDataFromExcelFile("contact", 9, 2);
		String OfficePhone = FileUtility.getDataFromExcelFile("contact", 9, 3);
		String ContactName = FileUtility.getDataFromExcelFile("contact", 9, 4);
		String Mobile = FileUtility.getDataFromExcelFile("contact", 9, 5);
		String Email = FileUtility.getDataFromExcelFile("contact", 9, 6);

		
		HomePage hp = new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();

		
		CampaignPage cps = new CampaignPage(driver);
		cps.getcampaignName().sendKeys(CampaignName);
		cps.getTargetSize().sendKeys(TargetSize);
		cps.getSubmit().click();
		hp.getx().click();

		
		
		
		hp.getContacts().click();
		hp.getCreateContacts().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getOrgName().sendKeys(OrgName);
		cp.getTitle().sendKeys(Title);
		cp.getDepartment().sendKeys(Department);
		cp.getOfficePhone().sendKeys(OfficePhone);
		cp.getContactName().sendKeys(ContactName);
		cp.getMobile().sendKeys(Mobile);
		cp.getEmail().sendKeys(Email);
		cp.getPlusIcon().click();

		
		
		String ParentWindow = driver.getWindowHandle();
		
		
		for(String window  : driver.getWindowHandles()) {
			if(!window.equals(ParentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		
		
		SelectCampaignPage scp = new SelectCampaignPage(driver);
		
		Select sl = new Select(scp.getCampName());
		sl.selectByVisibleText("Campaign Name");
		
		WebElement SearchCampaign = scp.getSearchCampaign();
		SearchCampaign.sendKeys(CampaignName);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(scp.getSelectBtn())).click(); 
		
		
		
		driver.switchTo().window(ParentWindow);
		
		
	}

}
