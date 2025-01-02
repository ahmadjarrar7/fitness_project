package TestFeature;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.*;

import static org.junit.Assert.*;

public class UserManagementFeature {
    private  final Gym gym;
    private  final Admin admin;
    private  Client client;
    private  Instructor instructor;
    private Integer integer;
    private UserActivity activity;
    public UserManagementFeature(Gym gym) {
        this.gym = gym;
        client=new Client("mohammad","nooh",2,"s12216940@stu.najah.edu",false);
        admin=new Admin("mohammad","nooh",1,"nwkhmhmd@gmail.com");
        instructor=new Instructor("mohammad","nooh",3,"nwkhmhmd@gmail.com",false);
        gym.addAdmin(admin);
        gym.addClient(client);
        gym.addInstructor(instructor);
    }
    @Given("an admin is logged in")
    public void an_admin_is_logged_in() {
        boolean expected= gym.checkAdmin(admin);
        assertTrue(expected);
    }
    @When("the admin adds a new client with {string} as first name, {string} as last name, {string} as email, and ID {int}")
    public final void the_admin_adds_a_new_client_with_as_first_name_as_last_name_as_email_and_id(String string,String string2,String string3,int int1) {
        client=new Client(string,string2,int1,string3,false);
        boolean expected=admin.addClient(client,gym);
        assertTrue(expected);
    }
    @Then("a client account should be created with the provided details")
    public void a_client_account_should_be_created_with_the_provided_details() {
        assertEquals("mohammad", client.getFirstName());
        assertEquals("nooh", client.getLastName());
        assertEquals(2, client.getID());
        assertEquals("s12216940@stu.najah.edu", client.getEmail());

    }
    @Then("the client should be inactive")
    public void the_client_should_be_inactive() {
        boolean expected=gym.checkClientActivation(client);
        assertFalse(expected);

    }
    @When("the admin adds a new instructor with {string} as first name, {string} as last name, {string} as email, and ID {int}")
    public final void the_admin_adds_a_new_instructor_with_as_first_name_as_last_name_as_email_and_id(String string, String string2, String string3, Integer int1) {
        instructor=new Instructor(string,string2,int1,string3,false);
        boolean expected=admin.addInstructor(instructor,gym);
        assertTrue(expected);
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
        boolean expected=gym.checkInstructorActivation(instructor);
        assertFalse(expected);
    }
    @When("the Admin wants to approve or deactivate instructors and clients")
    public void the_admin_wants_to_approve_instructors_and_clients() {
        boolean expected=admin.approveOrDeactivateInstructor(instructor,gym,true);
        assertTrue(expected);
        expected=admin.approveOrDeactivateClient(client,gym,true);
        assertTrue(expected);

    }
    @Then("Instructor and Client should be active or inactive")
    public void instructor_and_client_should_be_active_or_inactive() {
        assertTrue(true);
    }
    @When("the Admin wants to delete instructors or clients account")
    public void the_admin_wants_to_delete_instructors_or_clients_account() {
        gym.deleteClientAccount(client);
        gym.deleteInstructorAccount(instructor);
        assertTrue(true);
    }
    @Then("the account should be deleted")
    public void the_account_should_be_deleted() {
       assertFalse(gym.checkInstructor(instructor));
        assertFalse(gym.checkClient(client));
    }
    @Given("a user with ID {int}")
    public void a_user_with_id(Integer int1) {
        assertTrue(true);
        integer=int1;
        client.setID(integer);
    }
    @When("the user participate in the system")
    public void the_user_participate_in_the_system() {
        activity= new UserActivity(integer,"Login","The User Logged In");
        client.addActivity(activity);
        instructor.addActivity(activity);
        assertNotNull(activity);
    }
    @Then("the system should should record it")
    public void the_system_should_should_record_it() {
       assertNotNull(client.getActivity(activity));
    }




}
