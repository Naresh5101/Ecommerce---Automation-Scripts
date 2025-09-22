package Pages;

import java.util.List;
import java.util.Locale.Category;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class verifyAllProductsAndProductDetailPage {
	WebDriver driver;

	@FindBy(xpath = "//a[contains(text(),'Products')]")
	WebElement productBtnLoc;
	@FindBy(xpath = "//h2[contains(text(),'All Products')]")
	WebElement allProductLoc;

	@FindBy(xpath = "//div[@class='product-image-wrapper']")
	List<WebElement> ListOfProductLoc;

	@FindBy(xpath = "//a[@href='/product_details/1']")
	WebElement firstViewProdLoc;

	@FindBy(xpath = "//div[@class='product-information']//h2")
	WebElement productName;

	@FindBy(xpath = "//div[@class='product-information']//p[contains(text(),'Category')]")
	WebElement ProductCategory;

	@FindBy(xpath = "//div[@class='product-information']/p[normalize-space(b)='Availability:']")
	WebElement availability;

	@FindBy(xpath = "//div[@class='product-information']/p[normalize-space(b)='Condition:']")
	WebElement condition;

	@FindBy(xpath = "//div[@class='product-information']/p[normalize-space(b)='Brand:']")
	WebElement brand;

	public verifyAllProductsAndProductDetailPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void ProductBtnClick() {
		productBtnLoc.click();
	}

	public void allProductsContent() {
		allProductLoc.click();
	}

	public void TotalProductList() {
		System.out.println("Total products :" + ListOfProductLoc.size());
	}

	public void ClickFirstProduct() {
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
		firstViewProdLoc.click();
	}

	public boolean isproductnameVisible() {
		return productName.isDisplayed();
	}

	public boolean isproductCategoryVisible() {
		return ProductCategory.isDisplayed();
	}

	public boolean isproductAvailabilityVisible() {
		return availability.isDisplayed();
	}

	public boolean isproductConditionVisible() {
		return condition.isDisplayed();
	}

	public boolean isproductBrandVisible() {
		return brand.isDisplayed();
	}

}
