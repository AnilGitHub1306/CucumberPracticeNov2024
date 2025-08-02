package stepDefination;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;

public class CloseStepTest extends BaseClassTest {

	@After
	public void tearDown(Scenario sc) throws Throwable {

//		if (sc.isFailed() == true) {
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			File srcFile = ts.getScreenshotAs(OutputType.FILE);
//			File trgFile = new File(".//Screenshot//" + sc.getName() + ".png");
//			FileHandler.copy(srcFile, trgFile);
//			log.info("Screenshot taken for: " + sc.getName());

	//	}
		if (driver != null) {
			driver.quit();
			log.info("Browser tabs are closed------------------------------------------------------------");
	          driver = null;
		}
		
	}
}
