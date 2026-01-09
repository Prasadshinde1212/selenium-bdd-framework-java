package MyTestRunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Admin\\eclipse-workspace\\BDDCucumberFramework\\src\\test\\resources\\Features\\Register\\AddToCartProduct.feature", 
glue = {"RegisterDefinitions" }, 
plugin = { "pretty" },
dryRun=false,    //Checks if all the steps have step definition.
monochrome=true  //Display the console output in readable way 
		
		)
public class AddToCartProductTestRunner {
	
}
