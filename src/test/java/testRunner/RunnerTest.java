package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions (
				features=".//Features",
				glue="stepDefination",
				dryRun=false, // true- run dryrun to check all the steps are implemented or not , for actual execution make it false.
				monochrome=false, // false= to print consol output in readable format, true+ for non color full consol
				plugin= {"pretty","html:target/cucumber-reports/cucumberReport.html"}
				//tags= "@All"
				
				)
public class RunnerTest extends AbstractTestNGCucumberTests {

}
 