package Runner_Files;


import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/FeatureFile/Login_Logout.feature",
    glue = "Step_Definitions",
    monochrome = true,
    dryRun = false,
    plugin = {
        "pretty",
        "html:target/cucumber-report",
        "json:target/cucumber.json",
        "junit:target/cucumber-results.xml",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    }
)
public class Test_Runner {
	@BeforeClass
	public static void beforeAll() {
	    String ts = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
	    System.setProperty("extent.reporter.spark.start", "true");
	    System.setProperty("extent.reporter.spark.out", "Reports/Spark/ExtentSpark_" + ts + ".html");
	    System.setProperty("extent.reporter.spark.config", "ConfigFiles/extent-config.xml");
	}
	
}
