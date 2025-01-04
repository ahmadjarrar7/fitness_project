package views;

import MainClasses.Gym;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainView {
    static final Logger logger = Logger.getLogger(MainView.class.getName());
    private final Gym gym;
    public MainView(Gym gym) {
        this.gym = gym;
    }
    public void displayMainMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            logger.info("\n===== Fitness Management System =====");
            logger.info("1. Admin Purpose");
            logger.info("2. Instructor Purpose");
            logger.info("3. Client Purpose");
            logger.info("4. Exit");
            logger.info("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                logger.info("Invalid input. Please enter a number.");
            }
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> AdminVerification.adminVerification(gym);
                case 2 -> ClientVerification.clientVerification(gym);
                case 3 -> InstructorVerification.instructorVerification(gym);
                case 4 -> logger.info("Exiting... Goodbye!");
                default -> logger.info("Invalid choice. Please try again.");
            }
        } while(choice != 4);
    }
}
