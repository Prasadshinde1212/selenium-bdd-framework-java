package MyTestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(
	features = "src\\test\\resources\\Features\\Login",
	glue= {"StepDefinitions"},
	plugin= {"pretty", "json:report_json/cucumber.json"},  
	dryRun=false,    //Checks if all the steps have step definition.
	monochrome=true  //Display the console output in readable way 
	 
		)

public class TestRunner {
	 
	
}
