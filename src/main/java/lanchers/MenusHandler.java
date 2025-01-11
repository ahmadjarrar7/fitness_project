package lanchers;

import controllers.InstructorController;
import emailservices.EmailServiceVerification;
import model.Gym;
import scanners.CustomizedScanners;
import views.*;

import java.util.Scanner;
import java.util.logging.Logger;

public class MenusHandler {
    private static final Logger logger = Logger.getLogger(MenusHandler.class.getName());
    private static final String INVALID_CHOICE = "Invalid Choice :( !";
    private static final String CHOICE = "choice";
    private MenusHandler(){}
    public static void mainMenuHandler() {
        while (true) {
            MainView.displayMainMenu();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            if(choice == 4)
                break;
            mainMenuOptions(choice);
        }
    }
    private static void mainMenuOptions(int choice)  {
        switch (choice) {
            case 1 -> {
                if(LoginView.loginAdminView()) {
                    adminVerificationHandler();
                }
                else{
                    logger.info("Try Again");
                }
            }
            case 2 -> {
                if(LoginView.loginClientView()) {
                    clientVerificationHandler();                }
                else{
                    logger.info("Try Again");
                }
            }
            case 3 -> {
                if(LoginView.loginInstructorView()) {
                    instructorVerificationHandler();
                }
                else{
                    logger.info("Try Again");
                }
            }
            default ->
                logger.warning(INVALID_CHOICE);

        }
    }

    private static void clientVerificationHandler() {
        try {
            EmailServiceVerification sender=new EmailServiceVerification();
            sender.sendEmail(Gym.getCurrentClient().getEmail());
            LoginView.loginVerification();
            String choice2 = CustomizedScanners.scanNonEmptyString("Enter The Code:", new Scanner(System.in));
            assert choice2 != null;
            if(choice2.equals(sender.getNewPassword())){
                clientMenuHandler();
            }
            else{
                logger.info("Invalid Code");
            }
        }catch (Exception e){
            logger.warning(INVALID_CHOICE);
        }

    }

    private static void instructorMenuHandler() {
        while(true) {
            InstructorView.instructorView();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            instructorOption(choice);
            if(choice == 8){
                break;
            }
        }
    }

    private static void instructorOption(int choice) {
        switch (choice) {
            case 1 :
                InstructorView.createProgramView();
                break;
            case 2 :
                InstructorView.updateProgramView();
                break;
            case 3 :
                InstructorView.deleteProgramView();
                break;
            case 4:
                InstructorView.setupScheduleView();
                break;
            case 5:
                InstructorView.messageYourClients();
                break;
            case 6:
                InstructorView.progressReport();
                break;
            default:
                logger.warning(INVALID_CHOICE);

        }
    }

    private static void clientMenuHandler() {
        while (true) {
            ClientView.clientView();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            clientOption(choice);
            if(choice == 6){
                break;
            }
        }
    }

    private static void clientOption(int choice) {
        switch (choice){
            case 1: ClientView.accountManagement();
            break;
            case 2: ClientView.programExplorationAndEnrollment();
            break;
            case 3: ClientView.trackPersonalFitness();
            break;
            case 4: ClientView.programRatingView();
            break;
            case 5: ClientView.giveFeedbackView();
            break;
            default:
                logger.warning(INVALID_CHOICE);
        }
    }
    public static void adminVerificationHandler(){
            try {
                EmailServiceVerification sender=new EmailServiceVerification();
                sender.sendEmail(Gym.getCurrentAdmin().getEmail());
                LoginView.loginVerification();
                String choice2 = CustomizedScanners.scanNonEmptyString("Enter The Code:", new Scanner(System.in));
                assert choice2 != null;
                if(choice2.equals(sender.getNewPassword())){
                    adminMenuHandler();
                }
                else{
                    logger.info("Invalid Code");
                }
            }catch (Exception e){
                logger.warning(INVALID_CHOICE);
            }

    }
    public static void instructorVerificationHandler(){
        try {
            EmailServiceVerification sender=new EmailServiceVerification();
            sender.sendEmail(Gym.getCurrentInstructor().getEmail());
            LoginView.loginVerification();
            String choice2 = CustomizedScanners.scanNonEmptyString("Enter The Code:", new Scanner(System.in));
            assert choice2 != null;
            if(choice2.equals(sender.getNewPassword())){
                instructorMenuHandler();
            }
            else{
                logger.info("Invalid Code");
            }
        }catch (Exception e){
            logger.warning(INVALID_CHOICE);
        }

    }

    public static void adminMenuHandler() {
        while (true) {
            AdminView.adminView();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            adminOptions(choice);
            if(choice == 12)
                break;
        }
    }

    private static void adminOptions(int choice) {
        switch (choice) {
            case 1: AdminView.addClientView();
            break;
            case 2: AdminView.updateClientView();
            break;
            case 3: AdminView.deleteClientView();
            break;
            case 4: AdminView.addInstructorView();
            break;
            case 5: AdminView.updateInstructorView();
            break;
            case 6: AdminView.deleteInstructorView();
            break;
            case 7: AdminView.approveInstructorView();
            break;
            case 8: AdminView.listUserActivityView();
            break;
            case 9: AdminView.listPrograms();
            break;
            case 10: AdminView.contentManagement();
            break;
            case 11: AdminView.feedbackHandlerView();
            break;
            default:
                logger.warning(INVALID_CHOICE);
        }
    }
    public static void updateProgramHandler(){
        int choice;
        logger.info("1.ProgramId\n2.program title\n3.focus Area\n4.Program Duration\n5.Program Difficulty\n6.Price");
        do {
            choice = CustomizedScanners.scanInt("choice", new Scanner(System.in));
        }  while(choice<0||choice>6);
        InstructorController.updateProgram(choice);
    }

}
