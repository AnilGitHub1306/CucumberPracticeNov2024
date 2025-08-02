package stepDefination;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pageObject.HomePageClass;
import pageObject.LoginPageClass;

public class BaseClassTest {

	public static WebDriver driver;
	public static Logger log;
	public LoginPageClass loginObj;
	public HomePageClass homeObj;
	
	
	
}
