package TestFeature;

import controllers.InstructorController;
import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.Gym;
import model.Program;
import static org.junit.Assert.*;


public class AddingProgramFeature {
    Program program;

    @When("The current instructor wants to add a program")
    public void the_current_instructor_wants_to_add_a_program() {
        program=new Program("P005","Legs Advanced", ProgramDuration.ONE_WEEK, ProgramDifficulty.BEGINNER);
        InstructorController.setProgram(program);
    }
    @Then("the program should be added")
    public void the_program_should_be_added() {
        assertEquals(InstructorController.getProgram(), program);
    }

}
