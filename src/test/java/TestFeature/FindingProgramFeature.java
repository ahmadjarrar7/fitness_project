package TestFeature;

import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Program;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class FindingProgramFeature {
    private Program program;
    @When("the current client wants to find a program by its ID and it is exist")
    public void the_current_client_wants_to_find_a_program_by_its_id_and_it_is_exist() {
        program= ClientController.findProgramById("P001");
    }
    @Then("it should be found")
    public void it_should_be_found() {
        assertNotNull(program);
    }
    @When("the current client wants to find a program by its ID and it is not exist")
    public void the_current_client_wants_to_find_a_program_by_its_id_and_it_is_not_exist() {
        program=ClientController.findProgramById("P011");
    }
    @Then("it shouldn't be found")
    public void it_shouldn_t_be_found() {
        assertNull(program);
    }
}
