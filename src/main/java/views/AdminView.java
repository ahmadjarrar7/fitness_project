package views;

import controllers.AdminController;
import controllers.ContentController;
import controllers.FeedbackController;
import scanners.CustomizedScanners;
import model.*;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Logger;

import static java.lang.String.valueOf;

public class AdminView {
    private static final Logger logger = Logger.getLogger(AdminView.class.getName());
    private static String firstname;
    private static String lastname;
    private static String email;
    private static int id;
    private AdminView(){}

    public static void adminView(){
        logger.info("=====Admin View=====\n1.Add Client\n2.Update Client\n3.Delete Client\n4.Add Instructor\n5.Update Instructor\n6.Delete Instructor\n7.Approve Instructor registration\n8.List User's Activity\n9.List Programs\n10.Content Management\n11.Handling Feedback\n12.Back");
    }

    public static void addClientView() {
        logger.info("=====Add Client View=====\n");
        extracted();
        Gym.addClient(new Client(firstname,lastname,id,email));
        logger.info("=====Client adding successfully=====\n");
    }

    public static void updateClientView() {
        logger.info("=====Update Client View=====\n");
        int id= CustomizedScanners.scanInt("ID for client",new Scanner(System.in));
        if(Gym.searchClient(id)==null){
            logger.info("=====Client does not exist=====\n");
        }
        else{
            String s="=====Client found=====\n"+Gym.searchClient(id)+"Select what to change\n1.FirstName\n2.LastName\n3.Email\n4.ID";
            logger.info(s);
            int choice= CustomizedScanners.scanInt("Choice",new Scanner(System.in));
            if(choice>4||choice<1&&(choice!=-1)){
                logger.info("=====Invalid Choice=====\n");
            }
            else{
                switch(choice){
                    case 1:
                        String firstname= CustomizedScanners.scanNonEmptyString("New FirstName",new Scanner(System.in));
                        AdminController.updateClient(choice,id,firstname);
                        break;
                    case 2:
                        String lastname= CustomizedScanners.scanNonEmptyString("New LastName",new Scanner(System.in));
                        AdminController.updateClient(choice,id,lastname);
                        break;
                    case 3:
                        String email= CustomizedScanners.scanNonEmptyString("New Email",new Scanner(System.in));
                        AdminController.updateClient(choice,id,email);
                        break;
                    case 4:
                        int newId =CustomizedScanners.scanInt("New ID",new Scanner(System.in));
                        AdminController.updateClient(choice,id,valueOf(newId));
                        break;
                    default:
                        logger.info("=====Something wrong=====");
                }
            }
        }
    }

    public static void deleteClientView() {
        logger.info("=====Delete Client View=====\n");
        int id= CustomizedScanners.scanInt("Client ID",new Scanner(System.in));
        if(Gym.searchClient(id)==null){
            logger.info("=====Client does not exist=====\n");
        }
        else{
            logger.info("=====Client deleted=====\n");
            AdminController.removeClient(id);
        }
    }

    public static void addInstructorView() {
        logger.info("=====Add Instructor View=====\n");
        extracted();
        Gym.addInstructor(new Instructor(firstname,lastname,id,email,false));
        logger.info("=====Instructor adding successfully=====\n");
    }
    public static void extracted(){
        do {
            firstname = CustomizedScanners.scanNonEmptyString("FirstName", new Scanner(System.in));
        } while (firstname == null);
        do {
            lastname = CustomizedScanners.scanNonEmptyString("LastName", new Scanner(System.in));
        } while (lastname == null);
        do {
            email = CustomizedScanners.scanNonEmptyString("Email", new Scanner(System.in));
        } while (email == null);
        do {
            id = CustomizedScanners.scanInt("ID", new Scanner(System.in));
        } while (id == -1);
    }

    public static void updateInstructorView() {
        logger.info("=====Update Instructor View=====\n");
        int id= CustomizedScanners.scanInt("ID for Instructor",new Scanner(System.in));
        if(Gym.searchInstructor(id)==null){
            logger.info("=====Instructor does not exist=====\n");
        }
        else{
            String k="=====Instructor found=====\n"+Gym.searchInstructor(id)+"Select what to change\n1.FirstName\n2.LastName\n3.Email\n4.ID";
            logger.info(k);
            int choice= CustomizedScanners.scanInt("Choice",new Scanner(System.in));
            if(choice>4||choice<1&&(choice!=-1)){
                logger.info("=====Invalid Choice=====\n");
            }
            else{
                switch(choice){
                    case 1:
                        String firstname= CustomizedScanners.scanNonEmptyString("New FirstName",new Scanner(System.in));
                        AdminController.updateInstructor(choice,id,firstname);
                        break;
                    case 2:
                        String lastname= CustomizedScanners.scanNonEmptyString("New LastName",new Scanner(System.in));
                            AdminController.updateInstructor(choice,id,lastname);
                        break;
                    case 3:
                        String email= CustomizedScanners.scanNonEmptyString("New Email",new Scanner(System.in));
                        AdminController.updateInstructor(choice,id,email);
                        break;
                    case 4:
                        int newId =CustomizedScanners.scanInt("New ID",new Scanner(System.in));
                        AdminController.updateInstructor(choice,id,valueOf(newId));
                        break;
                    default:
                        logger.info("=====Something wrong=====");
                }
            }
        }

    }

    public static void deleteInstructorView() {
        logger.info("=====Delete Instructor View=====\n");
        int id= CustomizedScanners.scanInt("Instructor ID",new Scanner(System.in));
        if(Gym.searchInstructor(id)==null){
            logger.info("=====Instructor does not exist=====\n");
        }
        else{
            logger.info("=====Instructor deleted=====\n");
            AdminController.removeInstructor(id);
        }
    }

    public static void approveInstructorView() {
        logger.info("=====Approve Instructor View=====\n");
        StringBuilder builder= new StringBuilder();
        builder.append("=====List of Pending Instructors=====\n");
        List<Instructor> pendingInstructors=AdminController.getPendingInstructors();
        if(pendingInstructors.isEmpty()){
            logger.info("=====No pending Instructors=====\n");
            return;
        }
        int count=1;
        for(Instructor instructor:pendingInstructors){
            builder.append(count).append(".").append(instructor).append("\n");
            count++;
        }
        String c=builder.toString();
        logger.info(c);
        int choice;
        do {
            choice = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
            if(choice>=count||choice<1&&(choice!=-1)){
                logger.info("=====Choose a proper choice=====\n");
            }
        }while((choice>=count)||(choice<=0));
        AdminController.approveInstructor(choice);
    }

    public static void listUserActivityView() {
        logger.info("=====List User Activity View=====\n");
        int choice;
        do {
            choice = CustomizedScanners.scanInt("Enter User ID", new Scanner(System.in));
            if((Gym.searchInstructor(choice)==null)&&(Gym.searchClient(choice)==null)){
                logger.info("=====User does not exist=====\n");
                return;
            }
            else if(Gym.searchInstructor(choice)!=null){
                AdminController.listInstructorActivity(Objects.requireNonNull(Gym.searchInstructor(choice)));
            }
            else{
                AdminController.listClientActivity(Objects.requireNonNull(Gym.searchClient(choice)));
            }
        }while(choice==-1);
    }

    public static void listPrograms() {
        logger.info("=====List Programs=====\n");
        StringBuilder builder= new StringBuilder();
        for(Program p:Gym.getPrograms()){
            builder.append(p).append("\n");
        }
        String v=builder.toString();
        logger.info(v);
    }

    public static void contentManagement() {
        logger.info("=====Content Management =====\n");
        StringBuilder builder= new StringBuilder();
        int count=0;
        for(Content c:ContentController.getContentList()){
            builder.append(c).append("\n");
            count++;
        }
        if(count==0){
            logger.info("=====No Content=====\n");
        }
        else {
            String f=builder.toString();
            logger.info(f);
        }
    }

    public static void feedbackHandlerView() {
        logger.info("=====Feedback Handler View=====\n");
        StringBuilder builder= new StringBuilder();
        builder.append("=====List of Pending Feedbacks =====\n");
        for(Feedback f:AdminController.listPendingFeedbacks()){
            builder.append(f).append("\n");
        }
        if(AdminController.listPendingFeedbacks()==null){
            logger.info("=====No PendingFeedbacks=====\n");
            return ;
        }
        else {
            String s=builder.toString();
        logger.info(s);
        }
        // Ask Admin if they want to respond to any feedback
        Scanner scanner = new Scanner(System.in);
        logger.info("Would you like to respond to any of the feedbacks? (yes/no)");

        String adminResponse = scanner.nextLine().trim().toLowerCase();
        if ("yes".equals(adminResponse)) {
            // Ask which feedback ID they want to respond to
            logger.info("Enter the Feedback ID you want to respond to:");
            String feedbackId = scanner.nextLine().trim();

            // Find the feedback by ID
            Feedback feedbackToRespond = FeedbackController.findFeedbackById(feedbackId);
            if (feedbackToRespond != null) {
                // If feedback is found, allow the admin to respond
                String s="You are responding to the following feedback:\n" + feedbackToRespond;
                logger.info(s);
                logger.info("Enter your response to this feedback:");

                String response = scanner.nextLine().trim();
                feedbackToRespond.respond(response);  // Admin responds to the feedback

                FeedbackController.updateFeedback(feedbackToRespond);

                logger.info("Feedback response has been successfully updated.");
            } else {
                logger.info("Feedback with the given ID not found.");
            }
        } else if ("no".equals(adminResponse)){
            logger.info("No feedback selected for response.");
        }
        else{
            logger.info("Wrong entry!!");
        }

    }
}
