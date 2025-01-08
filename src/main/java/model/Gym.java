package model;

import controllers.ClientController;
import enumrations.*;
import lanchers.MenusHandler;

import java.time.DayOfWeek;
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
    private static final List<Feedback> feedbacks=new ArrayList<>();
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
            if (a.getID()==admin.getID()) {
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
           report.append("\n");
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
    public static void clearGymData(){
        setCurrentClient(null);
        setCurrentInstructor(null);
        setCurrentAdmin(null);

    }
    public static void initGymWithData(){
        clearGymData();
        addAdmin(new Admin("Mohammad","Noah",1,"nwkhmhmd@gmail.com"));
        addClient(new Client("Ahmad","Taha",1,"khnj987@gmail.com"));
        addClient(new Client("Ayhan","Arel",2,"mwkhmhmd987@gmail.com"));
        addClient(new Client("Saif","Mohammad",100,"khnj789@gmail.com"));
        addInstructor(new Instructor("Naji","Amer",1,"mwkhmhmd789@gmail.com",true));
        addInstructor(new Instructor("Ahmad","Amer",2,"s12216846@stu.najah.edu",true));
        addInstructor(new Instructor("Mohammad","Wick",2,"s12216846@stu.najah.edu",false));
        String content="the machines are quite good.\n And the instructors are really helpful";
        String content2="the chest machine need to be fixed";
        addFeedback(new Feedback("Saif Mohammad",content, FeedbackType.FEEDBACK));
        addFeedback(new Feedback("Ahmad Amer",content2, FeedbackType.COMPLAINT));
        Program p=new Program("P001","Yoga", ProgramDuration.ONE_MONTH, ProgramDifficulty.BEGINNER);
        p.setInstructor(new Instructor("Ahmad","Amer",1,"s12216846@stu.najah.edu",true));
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
        Client c=searchClient(1);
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


