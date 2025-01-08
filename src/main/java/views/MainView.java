package views;

import model.Gym;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainView {
    static final Logger logger = Logger.getLogger(MainView.class.getName());
   private MainView() {

    }
    public static void displayMainMenu() {
        logger.info("\n===== Fitness Management System =====\n1. Admin Purpose\n2. Client Purpose\n3. Instructor Purpose\n4. Exit");
    }
}
