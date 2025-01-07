package model;

import enumrations.FeedbackType;
import enumrations.ProgramStatus;
import lanchers.MenusHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class Gym {
    private static final List<Admin> admins=new ArrayList<>();
    private static List<Client> clients=new ArrayList<>();
    private static final List<Instructor> instructors=new ArrayList<>();
    private static  List<Program> programs=new ArrayList<>();
    private static final ContentManagementSystem contentManagementSystem=new ContentManagementSystem();
    private static Admin currentAdmin= null;
    private static Client currentClient=null;
    private static Instructor currentInstructor=null;
    private static final Logger logger = Logger.getLogger(Gym.class.getName());
    private static List<Feedback> feedbacks=new ArrayList<>();
    private Gym() {
    }
    public static ContentManagementSystem getContentManagementSystem() {
        return contentManagementSystem;
    }
    public static List<Instructor> getInstructors() {
        return instructors;
    }
    public static Admin getCurrentAdmin() {
        return currentAdmin;
    }
    public static void setCurrentAdmin(Admin currentAdmin) {
        Gym.currentAdmin = currentAdmin;
    }
    public static Client getCurrentClient() {
        return currentClient;
    }
    public static void setCurrentClient(Client currentClient) {
        Gym.currentClient = currentClient;
    }
    public static void setCurrentInstructor(Instructor currentInstructor) {
        Gym.currentInstructor = currentInstructor;
    }
    public static Instructor getCurrentInstructor() {
        return currentInstructor;
    }

    public static boolean checkAdmin(Admin admin) {
        boolean found = false;
        for (Admin a : admins) {
            if (a.equals(admin)) {
                found = true;
                break;
            }
        }
        return found;
    }
    public static Admin searchAdmin(int id) {
        for (Admin a : admins) {
            if(a.getID()==id){
                return a;
            }
        }
        return null;
    }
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

    public static void addAdmin(Admin admin) {
        admins.add(admin);
    }

    public static Client searchClient(int id) {
        for (Client c : clients) {
            if(c.getID()==id){
                return c;
            }
        }
        return null;
    }

    public static Instructor searchInstructor(int i) {
        for (Instructor ia : instructors) {
            if(ia.getID()==i){
                return ia;
            }
        }
        return null;
    }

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

    public boolean checkClientActivation(Client client) {
        boolean active = false;
        for (Client c : clients) {
            if (c.equals(client)) {
                active = c.getState();
            }
        }
        return active;
    }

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

    public static boolean approveOrDeactivateInstructor(Instructor instructor, boolean state) {
        for (Instructor d : instructors) {
            if (d.equals(instructor)) {
                d.setState(state);
                return d.getState();
            }
        }
        return !state;
    }

    public static boolean approveOrDeactivateClient(Client client, boolean state) {
        for (Client c : clients) {
            if (c.equals(client)) {
                c.setState(state);
                return c.getState();
            }
        }
        return !state;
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

    public static void setPrograms(List<Program> programs2) {
        programs = programs2;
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
        }
        report.append("************************************************\n");
        logger.info(report.toString());
    }

    public static void setClients(List<Client> clientList) {
        clients = clientList;
    }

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
        System.out.println("Active Programs:");
        for (Program program : activePrograms) {
            System.out.println(program.getProgramTitle());
        }

        System.out.println("Completed Programs:");
        for (Program program : completedPrograms) {
            System.out.println(program.getProgramTitle());
        }
    }

    public static List<Program> getPrograms() {
        return programs;
    }

}


