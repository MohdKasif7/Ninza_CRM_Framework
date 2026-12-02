package Products;

import org.testng.annotations.Test;

import base_utility.BaseClass;
import object_repository.HomePage;

public class CreateProductsTest  extends BaseClass{
	
	@Test
	public void ProductTest() {
		
		
		HomePage hp = new HomePage(driver);
		hp.getProducts().click();
		hp.getAddProduct().click();
		
		
		
		
		
	}

}
