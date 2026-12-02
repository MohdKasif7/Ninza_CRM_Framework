package Campaigns;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import base_utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.JavaUtility;
import object_repo_Campaigns.CampaignPage;
import object_repository.HomePage;

public class CreateCampaignsTest extends BaseClass {

	@Test
	public void CampaignsTest() throws EncryptedDocumentException, IOException, InterruptedException {

		String CampaignName = FileUtility.getDataFromExcelFile("Campaign", 5, 1) + JavaUtility.generateRandomNumber();
		String TargetSize = FileUtility.getDataFromExcelFile("Campaign", 7, 4);

		HomePage hp = new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();


		CampaignPage cp = new CampaignPage(driver);
		cp.getcampaignName().sendKeys(CampaignName);
		cp.getTargetSize().sendKeys(TargetSize);
		cp.getSubmit().click();
		hp.getx().click();
	}
}
