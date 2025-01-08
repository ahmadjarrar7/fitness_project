package lanchers;

import controllers.InstructorController;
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
            mainMenuOptions(choice);
            if(choice == 4)
                break;
        }
    }
    private static void mainMenuOptions(int choice)  {
        switch (choice) {
            case 1 -> {
                if(LoginView.loginAdminView()) {
                    adminMenuHandler();
                }
                else{
                    logger.info("Try Again");
                }
            }
            case 2 -> {
                if(LoginView.loginClientView()) {
                    clientMenuHandler();
                }
                else{
                    logger.info("Try Again");
                }
            }
            case 3 -> {
                if(LoginView.loginInstructorView()) {
                    instructorMenuHandler();
                }
                else{
                    logger.info("Try Again");
                }
            }
            default ->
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
