package lanchers;

import Scanners.CustomizedScanners;
import views.LoginView;
import views.MainView;

import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Logger;

public class MenusHandler {
    private static final Logger logger = Logger.getLogger(MenusHandler.class.getName());
    private static final String INVALID_CHOICE = "Invalid Choice :( !";
    private static final String CHOICE = "choice";
    private MenusHandler(){}
    public static void mainMenuHandler() throws IOException {
        while (true) {
            MainView.displayMainMenu();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            mainMenuOptions(choice);
            if(choice == 5)
                break;
        }
    }
    private static void mainMenuOptions(int choice) throws IOException {
        if(choice == 1) {
            LoginView.loginAdminView();
            adminMenuHandler();
        } else if (choice == 2) {
            LoginView.loginClientView();
        } else if (choice == 3) {
            LoginView.loginInstructorView();
        } else {
            logger.warning(INVALID_CHOICE);
        }
    }
    public static void adminMenuHandler() {
        while (true) {
            MenusPrinter.printAdminMenu();
            int choice = CustomizedScanners.scanInt(CHOICE, new Scanner(System.in));
            adminOptions(choice);
            if(choice == 14)
                break;
        }
    }
}
