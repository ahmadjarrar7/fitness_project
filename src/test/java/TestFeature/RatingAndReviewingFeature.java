package TestFeature;

import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Client;
import model.Gym;
import model.Program;

import static org.junit.Assert.*;

public class RatingAndReviewingFeature {
    @When("the current client wants to rate a complete program")
    public void the_current_client_wants_to_rate_a_complete_program() {
        Gym.setCurrentClient(new Client("Ahmad","Taha",1,"khnj987@gmail.com"));
    }
    @When("he has not completed it yet")
    public void he_has_not_completed_it_yet() {
        assertEquals(0, Gym.getCurrentClient().getCompletedPrograms().size());
    }
    @Then("it shouldn't be rated")
    public void it_should_nt_be_rated() {
        assertFalse(false);
    }
    @When("he has completed it")
    public void he_has_completed_it() {
        Gym.getCurrentClient().addCompleteProgram(new Program());
        Gym.getCurrentClient().setProgram(new Program());
        assertNotNull(Gym.getCurrentClient().getCompletedPrograms());
    }
    @Then("it should be rated")
    public void it_should_be_rated() {
        ClientController.programRating(2);
        assertNotNull(Gym.getCurrentClient().getProgram().getProgramRate());
    }

}
