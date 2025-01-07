package views;

import Controllers.ClientController;
import Scanners.CustomizedScanners;
import model.Client;
import model.Gym;
import model.Program;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class ClientView {
    private static final Logger logger = Logger.getLogger(ClientView.class.getName());
    private ClientView(){

    }
    public static void clientView(){
        logger.info("=====Client View=====\n1.Account Management\n2.Programs Exploration and Enrollment\n3.Track personal fitness milestone\n4.View achievement or badges\n5.Rate and Review programs\n6.Give a feedback\n7.Back");
    }


    public static void accountManagement() {
        logger.info("===== Account Management View =====\n");

        // Get the current client details
        Client currentClient = Gym.getCurrentClient();

        // Building the output message to show current profile details
        String builder = "Welcome, " + currentClient.getFirstName() + " " + currentClient.getLastName() + "\n" +
                "Your Current Personal Details:\n" +
                "First Name: " + currentClient.getFirstName() + "\n" +
                "Last Name: " + currentClient.getLastName() + "\n" +
                "Email: " + currentClient.getEmail() + "\n" +
                "ID: " + currentClient.getID() + "\n" +
                "Age: " + currentClient.getAge() + "\n" +
                "Fitness Goals: " + currentClient.getFitnessGoals() + "\n" +
                "Dietary Preferences: " + currentClient.getDietaryPreferences() + "\n";

        logger.info(builder);
        Scanner scanner = new Scanner(System.in);
        logger.info("Which detail would you like to change?");
        logger.info("1. Age\n2. Fitness Goals\n3. Dietary Preferences\n4. Exit");

        int choice = CustomizedScanners.scanInt("Choice",new Scanner(System.in));
        // Process the user's choice
        boolean check=false;
        switch (choice) {
            case 1:
                logger.info("Enter your new Age: ");
                int newAge = scanner.nextInt();
                currentClient.setAge(newAge);
                logger.info("Age updated successfully.");
                break;

            case 2:
                logger.info("Enter your new Fitness Goals: ");
                String newFitnessGoals = scanner.nextLine();
                currentClient.setFitnessGoals(newFitnessGoals);
                logger.info("Fitness Goals updated successfully.");
                break;

            case 3:
                logger.info("Enter your new Dietary Preferences: ");
                String newDietaryPreferences = scanner.nextLine();
                currentClient.setDietaryPreferences(newDietaryPreferences);
                logger.info("Dietary Preferences updated successfully.");
                break;

            case 4:
                logger.info("Exiting account management.");
                break;

            default:
                logger.info("Invalid choice.");
                check=true;
                break;
        }
        if(!check) {
            ClientController.updateClient();
        }

    }

    public static void ProgramExplorationAndEnrollment() {
        logger.info("===== Program Exploration And Enrollment View =====\n");
        List<Program> programs =ClientController.listAllPrograms();
        StringBuilder builder = new StringBuilder();
        for (Program program : programs) {

        }
    }
}
