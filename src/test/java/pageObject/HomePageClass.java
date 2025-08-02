package pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageClass {

	private WebDriver driver=null;

	public HomePageClass(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='inventory_item']") private List<WebElement> homePageProducts;

	public int numberOfproductsOnHomePage(int numberofproduct) 
	{
		int NumberOfProductsOnHomePage = homePageProducts.size();
		return NumberOfProductsOnHomePage;
	}

}
