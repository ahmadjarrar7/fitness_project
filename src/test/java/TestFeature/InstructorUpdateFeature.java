package TestFeature;


import controllers.AdminController;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import model.Gym;
import org.junit.runner.RunWith;

import java.util.Objects;

import static org.junit.Assert.*;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class InstructorUpdateFeature {

    public InstructorUpdateFeature() {
        Gym.initGymWithData();
    }
    @When("the admin wants to update instructor's First Name with ID {int}")
    public void the_admin_wants_to_update_instructor_s_first_name_with_id(Integer int1) {
        AdminController.updateInstructor(1,int1,"Obada");
    }
    @Then("the instructor's First Name should be updated")
    public void the_instructor_s_first_name_should_be_updated() {
        assertEquals("Obada",(Objects.requireNonNull(Gym.searchInstructor(1)).getFirstName()));
    }
    @When("the admin wants to update instructor's Last Name with ID {int}")
    public void the_admin_wants_to_update_instructor_s_last_name_with_id(Integer int1) {
        AdminController.updateInstructor(2,int1,"Obada");
    }
    @Then("the instructor's Last Name should be updated")
    public void the_instructor_s_last_name_should_be_updated() {
        assertEquals("Obada",(Objects.requireNonNull(Gym.searchInstructor(1)).getLastName()));
    }
    @When("the admin wants to update instructor's email with ID {int}")
    public void the_admin_wants_to_update_instructor_s_email_with_id(Integer int1) {
        AdminController.updateInstructor(3,int1,"Obada@gmail.com");
    }
    @Then("the instructor's email should be updated")
    public void the_instructor_s_email_should_be_updated() {
        assertEquals("Obada@gmail.com",(Objects.requireNonNull(Gym.searchInstructor(1)).getEmail()));
    }
    @When("the admin wants to update instructor's ID with ID {int}")
    public void the_admin_wants_to_update_instructor_s_id_with_id(Integer int1) {
        AdminController.updateInstructor(4,int1,"123");

    }
    @Then("the instructor's ID should be updated")
    public void the_instructor_s_id_should_be_updated() {
        assertNotNull(Gym.searchInstructor(123));
    }


}
