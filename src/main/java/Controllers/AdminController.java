package Controllers;

import enumrations.FeedbackStatus;
import model.*;
import views.AdminView;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class AdminController {
    private static final Logger logger = Logger.getLogger(AdminController.class.getName());
    private AdminController(){

    }

    public static void updateClient(int choice,int id,String string){
        Client client = Gym.searchClient(id);
        Gym.removeClient(id);
        assert client != null;
        switch(choice){
            case 1:
                client.setFirstName(string);
                     break;
            case 2:
                client.setLastName(string);
                break;
            case 3:
                client.setEmail(string);
                break;
            case 4:
                client.setID(Integer.parseInt(string));
                break;
            default:
                logger.info("Something went wrong");
        }
        Gym.addClient(client);
    }
    public static boolean approveOrDeactivateInstructor(Instructor instructor, Gym gym,boolean state) {
        return (gym.approveOrDeactivateInstructor(instructor,state));
    }

    public static boolean approveOrDeactivateClient(Client client, Gym gym, boolean state) {
        return (gym.approveOrDeactivateClient(client,state));
    }

    public static void removeClient(int id) {
        Gym.removeClient(id);
    }

    public static void updateInstructor(int choice, int id, String string) {
        Instructor instructor = Gym.searchInstructor(id);
        Gym.removeInstructor(id);
        assert instructor != null;
        switch(choice){
            case 1:
                instructor.setFirstName(string);
                break;
            case 2:
               instructor.setLastName(string);
                break;
            case 3:
                instructor.setEmail(string);
                break;
            case 4:
                instructor.setID(Integer.parseInt(string));
                break;
            default:
                logger.info("Something went wrong");
        }
        Gym.addInstructor(instructor);
    }

    public static void removeInstructor(int id) {
        Gym.removeInstructor(id);
    }
    public static List<Instructor> getPendingInstructors() {
        List<Instructor> pendingInstructors = new ArrayList<>();
        for(Instructor c:Gym.getInstructors()){
            if(!c.getState())
                pendingInstructors.add(c);
        }
        return pendingInstructors;
    }

    public static void approveInstructor(int choice) {
        Instructor instructor = getPendingInstructors().get(choice-1);
        Gym.removeInstructor(instructor.getID());
        instructor.setState(true);
        Gym.addInstructor(instructor);
        logger.info("Instructor approved");
    }

    public static void listInstructorActivity(Instructor instructor) {
        List<UserActivity>activities=instructor.getActivities();
        StringBuilder builder = new StringBuilder();
        if(activities.isEmpty()){
            logger.info("No activities");
        }
        else {
            for(UserActivity a:activities){
                builder.append(a);
                builder.append("\n");
            }
            logger.info(builder.toString());
        }
    }

    public static void listClientActivity(Client client) {
        List<UserActivity>activities=client.getActivities();
        StringBuilder builder = new StringBuilder();
        if(activities.isEmpty()){
            logger.info("No activities");
        }
        else {
            for(UserActivity a:activities){
                builder.append(a);
                builder.append("\n");
            }
            logger.info(builder.toString());
        }
    }

    public static List<Feedback> listPendingFeedbacks() {
        return (FeedbackController.listFeedbackByStatus(FeedbackStatus.PENDING));
    }
}
