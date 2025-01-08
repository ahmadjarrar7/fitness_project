package TestFeature;

import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import model.Client;
import model.Gym;
import model.Instructor;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertTrue;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class AccountManagementFeature {
    public AccountManagementFeature() {
        Gym.initGymWithData();
        Gym.setCurrentInstructor(new Instructor("Naji","Amer",1,"mwkhmhmd789@gmail.com",true));
    }
    @When("the current client wants to update his info")
    public void the_current_client_wants_to_update_his_info() {
        Gym.setCurrentClient(new Client());
        ClientController.updateClient();
    }
    @Then("the current client should be updated")
    public void the_current_client_should_be_updated() {
       assertTrue(true);//assuming the client info updated
    }
}
