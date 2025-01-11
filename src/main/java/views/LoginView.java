package views;

import controllers.Login;
import scanners.CustomizedScanners;
import model.Gym;

import java.util.Scanner;
import java.util.logging.Logger;

import static java.lang.String.valueOf;

public class LoginView {
    private static final Logger logger = Logger.getLogger(LoginView.class.getName());
    public static final String ID = "ID";

    private LoginView() {

    }
    public static boolean loginAdminView() {
            String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));

            if(Login.loginAdmin(Integer.parseInt(valueOf(id)))) {

                String welcomeMsg = "Hello, " + Gym.getCurrentAdmin().getFirstName();
                logger.info(welcomeMsg);
                return true;
            } else {
                logger.warning("Invalid ID!");
                return false;
            }
    }

    public static boolean loginClientView() {
        String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));
        if(Login.loginClient(Integer.parseInt(valueOf(id)))) {
            String welcomeMsg = "Hello, " + Gym.getCurrentClient().getFirstName();
            logger.info(welcomeMsg);
            return true;
        }
        else {
            logger.warning("Invalid ID!");
            return false;
        }
    }

    public static boolean loginInstructorView() {
        String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));
        if(Login.loginInstructor(Integer.parseInt(valueOf(id)))){
            String welcomeMsg = "Hello, " + Gym.getCurrentInstructor().getFirstName();
            logger.info(welcomeMsg);
            return true;
        }
        else{
            logger.warning("Invalid ID!");
            return false;
        }

    }
    public static void loginVerification() {
        logger.info("We have sent you a Verification Code.");
    }
}
