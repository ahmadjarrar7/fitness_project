package TestFeature;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.example.Admin;
import org.example.Gym;
import org.example.Program;
import org.junit.runner.RunWith;

import java.util.ArrayList;
import java.util.List;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class ProgramMonitoring {
    private final Gym gym;
    private final Admin admin;
    private List<Program> programs;
    public ProgramMonitoring(Gym gym) {
        this.gym = gym;
        admin=new Admin("mohammad","nooh",1,"nwkhmhmd@gmail.com");
        programs=new ArrayList<>();

    }
    @When("the admin wants to see statistics on the most popular programs")
    public void the_admin_wants_to_see_statistics_on_the_most_popular_programs() {

    }
    @Then("the statistics will appear")
    public void the_statistics_will_appear() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
