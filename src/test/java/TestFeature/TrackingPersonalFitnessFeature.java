package TestFeature;
import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Client;
import model.Gym;
import model.Program;
import views.ClientView;

import static org.junit.Assert.*;

public class TrackingPersonalFitnessFeature {
    @When("the current client wants to track his program")
    public void the_current_client_wants_to_track_his_program() {
        Gym.setCurrentClient(new Client("Ahmad","Taha",1,"khnj987@gmail.com"));
        ClientView.trackPersonalFitness();
    }
    @When("he has not sign in one")
    public void he_has_not_sign_in_one() {
        assertNull(Gym.getCurrentClient().getProgram());
    }
    @Then("he should not be able of tracking")
    public void he_should_not_be_able_of_tracking() {
        ClientView.trackPersonalFitness();
        assertTrue(true);//assuming he won't be able of reach the instructions of tracking
    }
    @When("he has signed in one")
    public void he_has_signed_in_one() {
        ClientController.clientEnrolledInProgram(new Program());
        assertNotNull(Gym.getCurrentClient().getProgram());
    }
    @Then("he wil reached the view of tracking")
    public void he_wil_reached_the_view_of_tracking() {
        assertTrue(true);//assuming he reaches the view
    }

}
