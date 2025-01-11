package model;

import enumrations.*;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
/**
 * The {@code Gym} class provides a centralized system to manage various entities in a gym,
 * including admins, clients, instructors, programs, and feedback. It offers utility methods
 * for operations such as adding, removing, searching, and tracking gym-related data.
 *
 * <p>This class utilizes static methods and variables to ensure a global and consistent state
 * across all gym operations. It is designed as a singleton to prevent instantiation.
 *
 * <p><b>Features:</b>
 * <ul>
 *   <li>Manage admins, clients, instructors, and programs</li>
 *   <li>Track feedback and manage content</li>
 *   <li>Provide detailed reports and analytics on gym activities</li>
 *   <li>Initialize gym with sample data for testing and setup</li>
 * </ul>
 *
 * <p><b>Usage Example:</b>
 * <pre>
 *     // Initialize gym with sample data
 *     Gym.initGymWithData();
 *
 *     // Add a new client
 *     Client newClient = new Client("John", "Doe", 101, "john.doe@gmail.com");
 *     Gym.addClient(newClient);
 *
 *     // Search for a client
 *     Client client = Gym.searchClient(101);
 *     if (client != null) {
 *         System.out.println("Client found: " + client.getFirstName());
 *     }
 * </pre>
 *
 * @version 1.0
 * @since 2025
 */
public class Gym {
    private static final List<Admin> admins=new ArrayList<>();
    private static List<Client> clients=new ArrayList<>();
    private static final List<Instructor> instructors=new ArrayList<>();
    private static  final List<Program> programs=new ArrayList<>();
    private static final ContentManagementSystem contentManagementSystem=new ContentManagementSystem();
    private static Admin currentAdmin= null;
    private static Client currentClient=null;
    private static Instructor currentInstructor=null;
    private static final Logger logger = Logger.getLogger(Gym.class.getName());
    private static final List<Feedback> feedbacks=new ArrayList<>();
    /**
     * Private constructor to prevent instantiation of the {@code Gym} class.
     */
    private Gym() {
    }
    /**
     * Retrieves the content management system for the gym.
     *
     * @return the {@code ContentManagementSystem} instance
     */
    public static ContentManagementSystem getContentManagementSystem() {
        return contentManagementSystem;
    }
    /**
     * Retrieves the list of instructors in the gym.
     *
     * @return a list of {@code Instructor} objects
     */
    public static List<Instructor> getInstructors() {
        return instructors;
    }

    /**
     * Retrieves the currently logged-in admin.
     *
     * @return the current {@code Admin}, or {@code null} if no admin is logged in
     */
    public static Admin getCurrentAdmin() {
        return currentAdmin;
    }
    /**
     * Sets the currently logged-in admin.
     *
     * @param currentAdmin the {@code Admin} to set as the current admin
     */
    public static void setCurrentAdmin(Admin currentAdmin) {
        Gym.currentAdmin = currentAdmin;
    }

    public static Client getCurrentClient() {
        return currentClient;
    }
    /**
     * Sets the currently logged-in client.
     *
     * @param currentClient the {@code Client} to set as the current client
     */
    public static void setCurrentClient(Client currentClient) {
        Gym.currentClient = currentClient;
    }
    /**
     * Sets the currently logged-in instructor.
     *
     * @param currentInstructor the {@code Instructor} to set as the current instructor
     */
    public static void setCurrentInstructor(Instructor currentInstructor) {
        Gym.currentInstructor = currentInstructor;
    }

    /**
     * Retrieves the currently logged-in instructor.
     *
     * @return the current {@code Instructor}, or {@code null} if no instructor is logged in
     */
    public static Instructor getCurrentInstructor() {
        return currentInstructor;
    }

    public static boolean checkAdmin(Admin admin) {
        boolean found = false;
        for (Admin a : admins) {
            if (a.getID()==admin.getID()) {
                found = true;
                break;
            }
        }
        return found;
    }
    /**
     * Searches for an admin in the gym by ID.
     *
     * @param id the ID of the admin to search for
     * @return the {@code Admin} object if found, or {@code null} if not found
     */
    public static Admin searchAdmin(int id) {
        for (Admin a : admins) {
            if(a.getID()==id){
                return a;
            }
        }
        return null;
    }

    /**
     * Adds a new client to the gym.
     *
     * @param client the {@code Client} object to be added
     */
    public static void addClient(Client client) {
        clients.add(client);
    }

    public static boolean checkClient(Client client) {
        for (Client c : clients) {
            if (c.equals(client)) {
                return true;
            }
        }
            return false;
        }
    /**
     * Adds a new admin to the gym.
     *
     * @param admin the {@code Admin} object to be added
     */
    public static void addAdmin(Admin admin) {
        admins.add(admin);
    }
    /**
     * Searches for a client in the gym by ID.
     *
     * @param id the ID of the client to search for
     * @return the {@code Client} object if found, or {@code null} if not found
     */

    public static Client searchClient(int id) {
        for (Client c : clients) {
            if(c.getID()==id){
                return c;
            }
        }
        return null;
    }
    /**
     * Searches for an instructor in the gym by ID.
     *
     * @param i the ID of the instructor to search for
     * @return the {@code Instructor} object if found, or {@code null} if not found
     */
    public static Instructor searchInstructor(int i) {
        for (Instructor ia : instructors) {
            if(ia.getID()==i){
                return ia;
            }
        }
        return null;
    }
    /**
     * Removes a client from the gym by ID.
     *
     * @param id the ID of the client to be removed
     */
    public static void removeClient(int id) {
        Client c = searchClient(id);
        clients.remove(c);
    }

    public static void removeInstructor(int id) {
        Instructor i = searchInstructor(id);
        instructors.remove(i);
    }

    public static void addFeedback(Feedback feedback) {
        feedbacks.add(feedback);
    }
    /**
     * Retrieves the list of feedback submitted to the gym.
     *
     * @return a list of {@code Feedback} objects
     */
    public static List<Feedback> getFeedbackList() {
        return feedbacks;
    }

    public static void removeFeedback(String id) {
        feedbacks.removeIf(f -> f.getFeedbackId().equals(id));
    }

    public static void addProgram(Program p) {
        programs.add(p);
    }

    public static void removeProgram(Program program) {
        programs.remove(program);
    }


    /**
     * Adds a new instructor to the gym.
     *
     * @param instructor the {@code Instructor} object to be added
     */
    public static void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public static boolean checkInstructorActivation(Instructor instructor) {
        boolean active = false;
        for (Instructor c : instructors) {
            if (c.equals(instructor)) {
                active = c.getState();
            }
        }
        return active;
    }




    public static void deleteClientAccount(Client client) {
      clients.remove(client);
    }

    public static void deleteInstructorAccount(Instructor instructor) {
        instructors.remove(instructor);
    }

    public static boolean checkInstructor(Instructor instructor) {
        for (Instructor d : instructors) {
            if (d.equals(instructor)) {
                return true;
            }
        }
        return false;
    }


    public static void showMostPopularProgram() {
        Map<Program, Integer> enrollmentCount = new HashMap<>();
        StringBuilder report =new StringBuilder();
        // Count enrollments for each program
        for (Client client : clients) {
            Program program = client.getProgram();
            if (program != null) {
                enrollmentCount.put(program, enrollmentCount.getOrDefault(program, 0) + 1);
            }
        }
        List<Map.Entry<Program, Integer>> sortedPrograms = enrollmentCount.entrySet()
                .stream()
                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
                .toList();
        if (enrollmentCount.isEmpty()) {
            logger.info("No clients are enrolled in any program.");
            return;
        }

        //Print programs and their enrollment counts
        report.append("************************************************\n");
        for (Map.Entry<Program, Integer> entry : sortedPrograms) {
           report.append(entry.getKey().getProgramTitle()).append(" - Enrollments: ").append(entry.getValue());
           report.append("\n");
        }
        report.append("************************************************\n");
        String s=report.toString();
        logger.info(s);
    }

    public static void setClients(List<Client> clientList) {
        clients = clientList;
    }
    /**
     * Retrieves the list of clients enrolled in the gym.
     *
     * @return a list of {@code Client} objects
     */
    public static List<Client> getClients() {
        return clients;
    }
    public static void trackActiveAndCompletedPrograms() {
        // Track active programs
        List<Program> activePrograms = new ArrayList<>();
        List<Program> completedPrograms = new ArrayList<>();

        for (Client client : clients) {
            if (client.getProgram() != null) {
                Program program = client.getProgram();
                if (program.getStatus() == ProgramStatus.ACTIVE) {
                    activePrograms.add(program);
                } else if (program.getStatus() == ProgramStatus.COMPLETED) {
                    completedPrograms.add(program);
                }
            }
        }

        // Print active and completed programs
        logger.info("Active Programs:");
        for (Program program : activePrograms) {
            logger.info(program.getProgramTitle());
        }

      logger.info("Completed Programs:");
        for (Program program : completedPrograms) {
            logger.info(program.getProgramTitle());
        }
    }

    public static List<Program> getPrograms() {
        return programs;
    }
    /**
     * Clears all gym data, including the current logged-in user and all stored entities.
     */
    public static void clearGymData(){
        setCurrentClient(null);
        setCurrentInstructor(null);
        setCurrentAdmin(null);

    }
    /**
     * Initializes the gym with sample data for testing purposes.
     */
    public static void initGymWithData(){
        clearGymData();
        addAdmin(new Admin("Mohammad","Noah",1,"nwkhmhmd@gmail.com"));
        addClient(new Client("Ahmad","Taha",1,"khnj987@gmail.com"));
        addClient(new Client("Ayhan","Arel",2,"mwkhmhmd987@gmail.com"));
        addClient(new Client("Saif","Mohammad",100,"khnj789@gmail.com"));
        addInstructor(new Instructor("Naji","Amer",1,"s12216846@stu.najah.edu",true));
        Instructor r=new Instructor("Ahmad","Amer",2,"khnj987@gmail.com",true);
        addInstructor(r);
        addInstructor(new Instructor("Mohammad","Wick",3,"s12218297@stu.najah.edu",false));
        String content="the machines are quite good.\n And the instructors are really helpful";
        String content2="the chest machine need to be fixed";
        addFeedback(new Feedback("Saif Mohammad",content, FeedbackType.FEEDBACK));
        addFeedback(new Feedback("Ahmad Amer",content2, FeedbackType.COMPLAINT));
        Program p=new Program("P001","Yoga", ProgramDuration.ONE_MONTH, ProgramDifficulty.BEGINNER);
        p.setInstructor(r);
        p.addSession(new Session(DayOfWeek.THURSDAY,"08:00","09:00"));
        p.addSession(new Session(DayOfWeek.SUNDAY,"08:00","09:00"));
        p.setFocusArea("Agility\n");
        addProgram(p);
        Program p2=new Program("P002","BodyBuilding",ProgramDuration.ONE_YEAR,ProgramDifficulty.ADVANCED);
        p2.addSession(new Session(DayOfWeek.MONDAY,"12:00","13:00"));
        p2.addSession(new Session(DayOfWeek.TUESDAY,"14:00","15:00"));
        p2.setInstructor(new Instructor("Naji","Amer",1,"mwkhmhmd789@gmail.com",true));
        p2.setFocusArea("Muscles Building in every and each part of your Body");
        addProgram(p2);
        Client c=searchClient(2);
        assert c != null;
        c.setProgram(p);
        Progress progress=new Progress();
        progress.setAttendance(Attendance.GOOD);
        progress.setCompletionRate(CompletionRate.IN_PROGRESS);
        c.setProgress(progress);
        removeClient(c.getID());
        addClient(c);
    }

}


