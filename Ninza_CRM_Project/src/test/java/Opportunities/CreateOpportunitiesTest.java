package Opportunities;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import object_repo_Campaigns.CampaignPage;
import object_repo_Leads.LeadsPage;
import object_repo_Leads.SelectCampaignPage;
import object_repo_Opportunity.OpportunityPage;
import object_repo_Opportunity.SelectLeadPage;
import object_repository.HomePage;

public class CreateOpportunitiesTest extends BaseClass {

	@Test
	public void OpportunitiesTest() throws EncryptedDocumentException, IOException {
		String CampaignName = FileUtility.getDataFromExcelFile("Campaign", 5, 1) + JavaUtility.generateRandomNumber();
		String TargetSize = FileUtility.getDataFromExcelFile("Campaign", 7, 4);

		String LeadsName = FileUtility.getDataFromExcelFile("Lead", 5, 0);
		String Company = FileUtility.getDataFromExcelFile("Lead", 1, 1);
		String LeadSource = FileUtility.getDataFromExcelFile("Lead", 5, 2);
		String Industry = FileUtility.getDataFromExcelFile("Lead", 1, 3);
		String AnnualRevenue = FileUtility.getDataFromExcelFile("Lead", 6, 4);
		String NoOfEmployees = FileUtility.getDataFromExcelFile("Lead", 6, 5);
		String Phone = FileUtility.getDataFromExcelFile("Lead", 5, 6);
		String Email = FileUtility.getDataFromExcelFile("Lead", 7, 7);
		String SecondaryEmail = FileUtility.getDataFromExcelFile("Lead", 8, 8);
		String LeadStatus = FileUtility.getDataFromExcelFile("Lead", 9, 9);

		HomePage hp = new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();

		CampaignPage cps = new CampaignPage(driver);
		cps.getcampaignName().sendKeys(CampaignName);
		cps.getTargetSize().sendKeys(TargetSize);
		cps.getSubmit().click();
		hp.getx().click();

		hp.getLeads().click();
		hp.getCreatLead().click();

		LeadsPage lp = new LeadsPage(driver);
		lp.getLeadName().sendKeys(LeadsName);
		lp.getCompany().sendKeys(Company);
		lp.getLeadSource().sendKeys(LeadSource);
		lp.getIndustry().sendKeys(Industry);
		lp.getAnnualRevenue().sendKeys(AnnualRevenue);
		lp.getNoOfEmployees().sendKeys(NoOfEmployees);
		lp.getPhone().sendKeys(Phone);
		lp.getEmail().sendKeys(Email);
		lp.getSecondaryEmail().sendKeys(SecondaryEmail);
		lp.getLeadSource().sendKeys(LeadStatus);
		lp.getPlusIcon().click();

		String ParentWindow = driver.getWindowHandle();

		for (String Window : driver.getWindowHandles()) {
			if (!Window.equals(ParentWindow)) {
				driver.switchTo().window(Window);
				break;
			}
		}

		SelectCampaignPage scp = new SelectCampaignPage(driver);
		Select sl = new Select(scp.getSearchCriteria());
		sl.selectByIndex(1);

		scp.getSearchInput().sendKeys(CampaignName);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(scp.getSelectButton())).click();

		driver.switchTo().window(ParentWindow);

		String OpportunityName = FileUtility.getDataFromExcelFile("Opportunity", 1, 0);
		String Amount = FileUtility.getDataFromExcelFile("Opportunity", 10, 1);
		String BusinessType = FileUtility.getDataFromExcelFile("Opportunity", 5, 2);
		String NextStep = FileUtility.getDataFromExcelFile("Opportunity", 3, 3);
		String SalesStage = FileUtility.getDataFromExcelFile("Opportunity", 6, 4);

		hp.getOpportunities().click();
		hp.getCreateOpportunity().click();

		OpportunityPage op = new OpportunityPage(driver);
		op.getOpportunityName().sendKeys(OpportunityName);
		op.getAmount().sendKeys(Amount);
		op.getBusinessType().sendKeys(BusinessType);
		op.getNextStep().sendKeys(NextStep);
		op.getSalesStage().sendKeys(SalesStage);
		op.getPlusIcon().click();

		String ParentWindow1 = driver.getWindowHandle();

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(ParentWindow1)) {
				driver.switchTo().window(window);
				break;

			}
		}

		SelectLeadPage slp = new SelectLeadPage(driver);
		Select sl1 = new Select(slp.getsearchcriteria());
		sl1.selectByValue("name");

		slp.getsearchinput().sendKeys(LeadsName);

	}

}
