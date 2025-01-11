package TestFeature;

import controllers.ClientController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Client;
import model.Gym;
import model.Program;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;


public class ProgramAndEnrollmentFeature {
    private List<Program> programs;
    public ProgramAndEnrollmentFeature() {
        programs = new ArrayList<>();
        Gym.setCurrentClient(new Client("Ahmad","Taha",1,"khnj987@gmail.com"));

    }
    @When("the current client wants to see all programs")
    public void the_current_client_wants_to_see_all_programs() {
        programs=ClientController.listAllPrograms();
    }
    @Then("it should be Listed")
    public void it_should_be_listed() {
        assertNotNull(programs);
    }
    @When("the current wants to enroll in a program")
    public void the_current_wants_to_enroll_in_a_program() {
        assertTrue(true);
    }
    @When("he has not already enrolled in one before")
    public void he_has_not_already_enrolled_in_one_before() {
        assertNull(ClientController.getClientProgram());
    }
    @Then("he should be enrolled")
    public void he_should_be_enrolled() {
        ClientController.clientEnrolledInProgram(Gym.getPrograms().getFirst());
        assertNotNull(ClientController.getClientProgram());
    }
    @When("the current client wants to enroll in a program")
    public void the_current_client_wants_to_enroll_in_a_program() {
        Gym.setCurrentClient(new Client("Ayhan","Arel",2,"mwkhmhmd987@gmail.com"));
        ClientController.clientEnrolledInProgram(new Program());
    }
    @When("he has already enrolled in one")
    public void he_has_already_enrolled_in_one() {
        assertNotNull(Gym.getCurrentClient().getProgram());
    }
    @Then("he shouldn't be enrolled")
    public void he_shouldn_t_be_enrolled() {
        assertNotEquals(Gym.getCurrentClient().getProgram(),new Program());
    }


}
