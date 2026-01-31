package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Feature",
        glue = "Stepdef",
        monochrome = true,
        plugin = {
    "pretty",
    "html:target/cucumber-report.html",
    "json:target/cucumber.json"
}

)
public class TestrunnerFb {

}
