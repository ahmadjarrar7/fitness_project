package TestFeature;

import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Client;
import model.Gym;
import model.Progress;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ProgressFeature {

    @When("the current client wants to update progress")
    public void the_current_client_wants_to_update_progress() {
        Progress progress = new Progress();
        Gym.getCurrentClient().setProgress(progress);
        Client client = Gym.getCurrentClient();
        client.setProgress(progress);
        Gym.setCurrentClient(client);
        ClientController.updateProgress(5,3);
    }
    @Then("it should be updated")
    public void it_should_be_updated() {
       double x=Gym.getCurrentClient().getProgress().getWeightLoss();
        double y=Gym.getCurrentClient().getProgress().getMuscleBuilding();
        assertEquals(5, x, 0.0);
        assertEquals(3, y, 0.0);
        assertTrue(true);
    }
}
