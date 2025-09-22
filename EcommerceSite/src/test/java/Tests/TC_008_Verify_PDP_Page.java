package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.homePage;
import Pages.testCasePage;
import Pages.verifyAllProductsAndProductDetailPage;

public class TC_008_Verify_PDP_Page extends BaseTest {
	
	@Test
	public void VerifyPDP() throws InterruptedException {
		// Initialize page objects
		homePage Home = new homePage(driver);
		verifyAllProductsAndProductDetailPage PDP = new verifyAllProductsAndProductDetailPage(driver);
		driver.get("http://automationexercise.com");
		
		Assert.assertTrue(Home.isHomePageVisible(),"Home page not visible");
		
		PDP.ProductBtnClick();
		PDP.allProductsContent();
		PDP.TotalProductList();
		//Thread.sleep(3000);
		PDP.ClickFirstProduct();
		
	// Verify that detail detail is visible: product name, category, price, availability, condition, brand
		Assert.assertTrue(PDP.isproductnameVisible(),"product name not visible");
		Assert.assertTrue(PDP.isproductCategoryVisible(),"product category not visible");
		Assert.assertTrue(PDP.isproductAvailabilityVisible(),"Product Availability not visible");
     	Assert.assertTrue(PDP.isproductConditionVisible(),"Product condition not visible");
        Assert.assertTrue(PDP.isproductBrandVisible(),"Product Brand not visible");		
        
     // Print details
        //System.out.println("===== Product Details =====");
        //System.out.println("Product Name: " + PDP.produ);
		/*
		 * System.out.println("Category: " + PDP.getProductCategory());
		 * System.out.println("Price: " + PDP.getProductPrice());
		 * System.out.println("Availability: " + PDP.getProductAvailability());
		 * System.out.println("Condition: " + PDP.getProductCondition());
		 * System.out.println("Brand: " + PDP.getProductBrand());
		 * System.out.println("===========================");
		 */
	}
}
