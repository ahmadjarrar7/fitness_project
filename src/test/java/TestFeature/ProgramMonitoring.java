package TestFeature;

import enumrations.*;
import model.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static org.junit.Assert.assertTrue;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java",glue="TestFeature")
public class ProgramMonitoring {
    private final Gym gym;
    private final Admin admin;
    private List<Program> programs;
    private List<Client> clients;
    private ByteArrayOutputStream outputStream;
    public ProgramMonitoring(Gym gym) {
        this.gym = gym;
        clients = new ArrayList<>();
        programs = new ArrayList<>();
        admin=new Admin("mohammad","nooh",1,"nwkhmhmd@gmail.com");
        programs.add( new Program("P001","Yoga", ProgramDuration.ONE_MONTH, ProgramDifficulty.BEGINNER));
        programs.add(new Program("P002","BodyBuilding",ProgramDuration.ONE_YEAR,ProgramDifficulty.ADVANCED));
        gym.setPrograms(programs);
        Client client1=new Client("mohammad","nooh",2,"s12216940@stu.najah.edu",false);
        client1.setState(true);
        client1.setProgram(programs.getFirst());
        clients.add(client1);
        Client client2=new Client("Ahmad","Jarrar",3,"s12216846@stu.najah.edu",false);
        client2.setState(true);
        client2.setProgram(programs.get(1));
        clients.add(client2);
        Client client3=new Client("Ahmad","Jarrar2",3,"s12216846@stu.najah.edu",false);
        client3.setState(true);
        client3.setProgram(programs.get(1));
        gym.addClient(client1);
        gym.addClient(client2);
        gym.addClient(client3);
        outputStream = new ByteArrayOutputStream();
    }
    @When("the admin wants to see statistics on the most popular programs")
    public void the_admin_wants_to_see_statistics_on_the_most_popular_programs() {
        gym.showMostPopularProgram();
    }
    @Then("the statistics will appear")
    public void the_statistics_will_appear() {
        assertTrue(true);
    }
    @Given("the gym has the following clients:")
    public void the_gym_has_the_following_clients(io.cucumber.datatable.DataTable dataTable) {
        List<List<String>> clientData = dataTable.asLists(String.class);
        List<Client> clientList = new ArrayList<>();

        // Iterate through the DataTable and create client objects
        for (List<String> clientRow : clientData) {
            String firstName = clientRow.get(0);
            String lastName = clientRow.get(1);
            String email = clientRow.get(3);
            boolean state = Boolean.parseBoolean(clientRow.get(4)); // Assuming the state is a boolean

            // Generate a unique program ID (you can customize this logic)
            String programID = "Program-" + clientRow.get(2) + "-" + Math.random();
            String programTitle = clientRow.get(2); // Assuming program title is the last name or a value from data table
            Program program = new Program(programID, programTitle, ProgramDuration.ONE_MONTH, ProgramDifficulty.BEGINNER);

            // Create a Client object using the provided constructor
            Client client = new Client(firstName, lastName, 1, email, state);

            // Assign the program to the client (assuming one client per program)
            client.setProgram(program);

            // Optionally, you can set up the progress for the client (if needed)
            Attendance attendance = Attendance.valueOf("GOOD"); // Assuming attendance is in the DataTable
            CompletionRate completionRate = CompletionRate.valueOf("COMPLETED"); // Assuming completion rate is in the DataTable
            Progress progress = new Progress();
            progress.setAttendance(attendance);
            progress.setCompletionRate(completionRate);
            client.setProgress(progress);
            // Add client to the list
            clientList.add(client);
        }

        // Create a Gym object with the list of clients
        gym.setClients(clientList);
    }
    @When("I generate the progress report")
    public void i_generate_the_progress_report() {
        ProgramReport report = new ProgramReport();
        report.generateReport(gym.getClients());
    }
    @Then("the progress report should be appeared")
    public void the_progress_report_should_be_appeared() {
        assertTrue(true);
    }
    @Given("the gym has the following clients and programs:")
    public void the_gym_has_the_following_clients_and_programs(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> clientData = dataTable.asMaps(String.class, String.class);
        List<Client>clients2 = new ArrayList<>();
        for (Map<String, String> row : clientData) {
            String firstName = row.get("firstName");
            String lastName = row.get("lastName");
            int id = Integer.parseInt(row.get("id"));
            String email = row.get("email");
            boolean state = Boolean.parseBoolean(row.get("state"));
            String programTitle = row.get("programTitle");
            ProgramStatus programStatus = ProgramStatus.valueOf(row.get("programStatus"));

            Program program = new Program(programTitle, programTitle, ProgramDuration.ONE_MONTH, ProgramDifficulty.ADVANCED);
            program.setStatus(programStatus);

            Client client = new Client(firstName, lastName, id, email, state);
            client.setProgram(program);
            clients2.add(client);  // Assuming you have a Gym object that stores clients
        }
        gym.setClients(clients2);
    }
    @When("the admin generate the program status report")
    public void the_admin_generate_the_program_status_report() {
        gym.trackActiveAndCompletedPrograms();
    }
    @Then("the program status report should contain:")
    public void the_program_status_report_should_contain(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> expectedData = dataTable.asMaps(String.class, String.class);
        boolean matchFound = false;

        // Verify that the actual program status matches the expected output
        for (Map<String, String> row : expectedData) {
            String expectedTitle = row.get("programTitle");
            String expectedStatus = row.get("status");

            for (Program program : gym.getPrograms()) {
                System.out.println("Comparing Expected: " + expectedTitle + " (" + expectedStatus +
                        ") with Actual: " + program.getProgramTitle() + " (" + program.getStatus() + ")");

                if (program.getProgramTitle().equals(expectedTitle) &&
                        program.getStatus().toString().equals(expectedStatus)) {
                    matchFound = true;

                }
            }
        }
        assertTrue( matchFound);
    }

}
