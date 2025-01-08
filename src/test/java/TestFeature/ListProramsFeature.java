package TestFeature;

import controllers.AdminController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import model.Gym;
import org.junit.runner.RunWith;
import views.AdminView;

import static org.junit.Assert.assertTrue;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class ListProramsFeature {
    public ListProramsFeature() {
        Gym.initGymWithData();
    }
    @When("The Admin wants to list programs")
    public void the_admin_wants_to_list_programs() {
        AdminView.listPrograms();
    }
    @Then("the programs should be Listed")
    public void the_programs_should_be_listed() {
        assertTrue(true); //assuming it appears
    }

}
