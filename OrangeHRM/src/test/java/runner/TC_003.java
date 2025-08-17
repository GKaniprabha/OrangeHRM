package runner;

import base.projectSpecificMethod;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features",
                 glue = "pages",
                 monochrome = true,
                 publish = true,
                 tags = "@deleteHRM")

public class TC_003 extends projectSpecificMethod{
	
         
}
