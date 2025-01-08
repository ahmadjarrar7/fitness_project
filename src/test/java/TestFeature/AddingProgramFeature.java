package TestFeature;

import controllers.InstructorController;
import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import model.Gym;
import model.Program;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class AddingProgramFeature {
    public AddingProgramFeature() {
        Gym.initGymWithData();
    }
    @When("The current instructor wants to add a program")
    public void the_current_instructor_wants_to_add_a_program() {
        Program p=new Program("P002","Legs Advanced", ProgramDuration.ONE_WEEK, ProgramDifficulty.BEGINNER);
        InstructorController.setProgram(p);
    }
    @Then("the program should be added")
    public void the_program_should_be_added() {
        assertNull(InstructorController.getProgram());
    }

}
