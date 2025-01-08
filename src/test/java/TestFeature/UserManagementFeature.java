package TestFeature;

import controllers.AdminController;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import model.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.runner.RunWith;

import java.util.Objects;

import static org.junit.Assert.*;
@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class UserManagementFeature {
    private Admin admin;
    private Client client=new Client();
    private Client client2=new Client();
    private Instructor instructor=new Instructor();
    private Integer integer;
    private UserActivity activity;
    private int id;

    public UserManagementFeature() {
       Gym.initGymWithData();

    }

    @Given("an admin is logged in")
    public void an_admin_is_logged_in() {
        admin=new Admin("Mohammad","Noah",1,"nwkhmhmd@gmail.com");
        boolean expected = Gym.checkAdmin(admin);
        assertTrue(expected);
    }

    @When("the admin adds a new client with {string} as first name, {string} as last name, {string} as email, and ID {int}")
    public final void the_admin_adds_a_new_client_with_as_first_name_as_last_name_as_email_and_id(String string, String string2, String string3, int int1) {
        client = new Client(string, string2, int1, string3);
        Gym.addClient(client);
    }

    @Then("a client account should be created with the provided details")
    public void a_client_account_should_be_created_with_the_provided_details() {
        assertEquals("mohammad", client.getFirstName());
        assertEquals("nooh", client.getLastName());
        assertEquals(2, client.getID());
        assertEquals("s12216940@stu.najah.edu", client.getEmail());

    }

    @When("the admin adds a new instructor with {string} as first name, {string} as last name, {string} as email, and ID {int}")
    public final void the_admin_adds_a_new_instructor_with_as_first_name_as_last_name_as_email_and_id(String string, String string2, String string3, Integer int1) {
        instructor = new Instructor(string, string2, int1, string3, false);
        Gym.addInstructor(instructor);
    }

    @Then("an Instructor account should be created with the provided details")
    public void an_instructor_account_should_be_created_with_the_provided_details() {
        assertEquals("Ahmad", instructor.getFirstName());
        assertEquals("Jarrar", instructor.getLastName());
        assertEquals(3, instructor.getID());
        assertEquals("s12216846@stu.najah.edu", instructor.getEmail());
    }

    @Then("the instructor should be inactive")
    public void the_instructor_should_be_inactive() {
        boolean expected = Gym.checkInstructorActivation(instructor);
        assertFalse(expected);
    }

    @When("the Admin wants to delete instructors or clients account")
    public void the_admin_wants_to_delete_instructors_or_clients_account() {
        Gym.deleteClientAccount(client);
        Gym.deleteInstructorAccount(instructor);
        assertTrue(true);
    }

    @Then("the account should be deleted")
    public void the_account_should_be_deleted() {
        assertFalse(Gym.checkInstructor(instructor));
        assertFalse(Gym.checkClient(client));
    }

    @Given("a user with ID {int}")
    public void a_user_with_id(Integer int1) {
        assertTrue(true);
        integer = int1;
        client.setID(integer);
    }

    @When("the user participate in the system")
    public void the_user_participate_in_the_system() {
        activity = new UserActivity(integer, "Login", "The User Logged In");
        client.addActivity(activity);
        instructor.addActivity(activity);
        assertNotNull(activity);
    }

    @Then("the system should should record it")
    public void the_system_should_should_record_it() {
        assertNotNull(client.getActivity(activity));
    }
    @When("the admin wants to update client's First Name with ID {int}")
    public void the_admin_wants_to_update_client_s_first_name_with_id(Integer int1) {
         id=int1;
       AdminController.updateClient(1,id,"Saif");
    }
    @Then("the client's First Name should be updated")
    public void the_client_s_first_name_should_be_updated() {
        assertEquals("Saif",AdminController.searchClient(id).getFirstName());
    }
    @When("the admin wants to update client's Last Name with ID {int}")
    public void the_admin_wants_to_update_client_s_last_name_with_id(Integer int1) {
        String s="Mohammad";
        AdminController.updateClient(2,int1,s);
    }
    @Then("the client's Last Name should be updated")
    public void the_client_s_last_name_should_be_updated() {
        assertEquals("Mohammad",AdminController.searchClient(100).getLastName());
    }
    @When("the admin wants to update client's email with ID {int}")
    public void the_admin_wants_to_update_client_s_email_with_id(Integer int1) {
        String s="khnj789@gmail.com";
        AdminController.updateClient(3,int1,s);
    }
    @Then("the client's email should be updated")
    public void the_client_s_email_should_be_updated() {
        assertEquals("khnj789@gmail.com",(Gym.searchClient(100)).getEmail());
    }
    @When("the admin wants to update client's ID with ID {int}")
    public void the_admin_wants_to_update_client_s_id_with_id(Integer int1) {
        String s="112";
        AdminController.updateClient(4,int1,s);
    }
    @Then("the client's ID should be updated")
    public void the_client_s_id_should_be_updated() {
        assertNotNull(Gym.searchClient(112));
    }


}
