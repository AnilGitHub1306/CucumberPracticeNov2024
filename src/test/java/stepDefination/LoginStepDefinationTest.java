package stepDefination;

import java.io.IOException;
import java.time.Duration;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import pageObject.HomePageClass;
import pageObject.LoginPageClass;
import utilities.Utility;

public class LoginStepDefinationTest extends BaseClassTest {

	
	
	
	@Before(value ="@Smoke")
	public void setup() throws IOException {
		log = Logger.getLogger("CucumberPracticeNov2024");
		PropertyConfigurator.configure("log4j.properties");
		 
	//	String browserName = Utility.propertyFile("BrowserName");
		String browserName = "Chrome";
		   
		if (browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			log.info("Chrome browser setup");
			driver = new ChromeDriver();
			log.info("Chrome browser open");
		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			log.info("Firefox browser setup");
			driver = new FirefoxDriver();
			log.info("Firefox browser open");
		}

		else if (browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			log.info("Edge browser setup");
			driver = new EdgeDriver();
			log.info("Edge browser open");
		}

		else {
			log.info("Provide correct browser name");
		}

		driver.manage().window().maximize();
		log.info("Window maximised");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		log.info("Implicit wait applied");
	}



	@Given("User launch the chrome browser")
	public void user_launch_the_chrome_browser() {

		loginObj = new LoginPageClass(driver);
		homeObj = new HomePageClass(driver);
	}

	@When("user navigate to the url {string}")
	public void user_navigate_to_the_url(String Url) {
		driver.get(Url);
		log.info("Url open");

	}

	@And("User enter the valid username {string}")
	public void user_enter_the_valid_username(String string) {
		loginObj.enterUserName(string);
		log.info("Enter username");
	}

	@And("User enter the valid password {string}")
	public void user_enter_the_valid_password(String string) {
		loginObj.enterPassword(string);
		log.info("Enter password");
	}

	@And("User click on login button")
	public void user_click_on_login_button() {
		loginObj.clickOnLoginButton();
		log.info("Click login button");
	}

	@SuppressWarnings("deprecation")
	@Then("Page title should be {string}")
	public void page_title_should_be(String string) {

		String actualPageTitle = driver.getTitle();
		String expectedPageTitle = string;
		log.info("actual Page Title: " + actualPageTitle);
		log.info("expected Page Title:" + expectedPageTitle);

		if (actualPageTitle.equals(expectedPageTitle)) {
			Assert.assertTrue(true);
			log.info("Page title matched");
		} else {
			Assert.assertTrue(false);
			log.info("Page title not matched");
		}
	}

	@And("User click on menu button")
	public void user_click_on_menu_button() {
		loginObj.clickOnMenuButton();
		log.info("Click on menu button");
	}

	@And("User click on logout button")
	public void user_click_on_logout_button() {
		loginObj.clickOnLogOutButton();
		log.info("Click on logout button");
	}

	
	@And("User close the browser")
	public void user_close_the_browser() throws IOException {
	
		//driver.close();
		log.info("Browser tabs are closed");
		
	}

//-----------------------------------product----------------------------------

	@Then("Number of product on the home page is {int}")
	public void number_of_product_on_the_home_page_is(int num) {
		homeObj.numberOfproductsOnHomePage(num);
		log.info("Number of product on home page is captured");
	}

	@Then("Error massage should be dispalyed as {string}")
	public void error_massage_should_be_dispalyed_as(String string) {
		String ActualErrorMassage = loginObj.LoginErrorMassage();
		String ExpectedErrorMassage = string;
		log.info("Actual Error Massage: " + ActualErrorMassage);
		log.info("Expected Error Massage: " + ExpectedErrorMassage);

		if (ActualErrorMassage.equals(ExpectedErrorMassage)) {
			Assert.assertTrue(true);
			log.info("Errror massage matched");
		}

		else {
			Assert.assertTrue(false);
			log.info("Error massage doen not matched");
		}
	}
}
