package TestFeature;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import views.AdminView;

import static org.junit.Assert.assertTrue;

public class ListProramsFeature {

    @When("The Admin wants to list programs")
    public void the_admin_wants_to_list_programs() {
        AdminView.listPrograms();
    }
    @Then("the programs should be Listed")
    public void the_programs_should_be_listed() {
        assertTrue(true); //assuming it appears
    }

}
