package MyTestRunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Admin\\eclipse-workspace\\BDDCucumberFramework\\src\\test\\resources\\Features\\Register\\SearchProduct.feature", 
glue = {"RegisterDefinitions" }, plugin = { "pretty" })
public class SearchProductTestRunner {

}
