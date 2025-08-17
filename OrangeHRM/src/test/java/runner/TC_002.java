package runner;

import base.projectSpecificMethod;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features",
                 glue = "pages",
                 monochrome = true,
                 publish = true,
                 tags = "@editHRM")

public class TC_002 extends projectSpecificMethod{
	
         
}
