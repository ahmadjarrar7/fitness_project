package views;

import Controllers.Login;
import Scanners.CustomizedScanners;
import model.Gym;

import java.util.Scanner;
import java.util.logging.Logger;

import static java.lang.String.valueOf;

public class LoginView {
    private static final Logger logger = Logger.getLogger(LoginView.class.getName());
    public static final String ID = "ID";

    private LoginView() {

    }
    public static void loginAdminView() {
            String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));

            if(Login.loginAdmin(Integer.parseInt(valueOf(id)))) {
                String welcomeMsg = "Hello, " + Gym.getCurrentAdmin().getFirstName();
                logger.info(welcomeMsg);
            } else {
                logger.warning("Invalid ID!");
            }
    }

    public static void loginClientView() {
        String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));
        if(Login.loginClient(Integer.parseInt(valueOf(id)))) {
            String welcomeMsg = "Hello, " + Gym.getCurrentClient().getFirstName();
            logger.info(welcomeMsg);
        }
        else {
            logger.warning("Invalid ID!");
        }
    }

    public static void loginInstructorView() {
        String id = CustomizedScanners.scanNonEmptyString(ID, new Scanner(System.in));
        if(Login.loginInstructor(Integer.parseInt(valueOf(id)))){
            String welcomeMsg = "Hello, " + Gym.getCurrentInstructor().getFirstName();
            logger.info(welcomeMsg);
        }
        else{
            logger.warning("Invalid ID!");
        }

    }
}
