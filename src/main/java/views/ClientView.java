package views;

import controllers.ClientController;
import controllers.FeedbackController;
import enumrations.FeedbackType;
import model.*;
import scanners.CustomizedScanners;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Logger;

public class ClientView {
    private static final Logger logger = Logger.getLogger(ClientView.class.getName());
    private ClientView(){

    }
    public static void clientView(){
        logger.info("=====Client View=====\n1.Account Management\n2.Programs Exploration and Enrollment\n3.Track personal fitness milestone\n4.Rate and Review a completed programs\n5.Give a feedback\n6.Back");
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

    public static void programExplorationAndEnrollment() {
        logger.info("===== Program Exploration And Enrollment View =====\n");
        List<Program> programs =ClientController.listAllPrograms();
        programs.sort(Comparator
                .comparing(Program::getProgramDifficulty) // Sort by Program Difficulty
                .thenComparing(Program::getFocusArea)); // Then, sort by Focus Area

        // Build the output string for the sorted programs
        StringBuilder builder = new StringBuilder();
        builder.append("Programs List Sorted by Difficulty and Focus Area:\n");
        // Iterate through the sorted list of programs and append them to the builder
        for (Program program : programs) {
            builder.append(program).append("\n");
        }

        // If no programs are found, display a message
        if (programs.isEmpty()) {
            builder.append("No programs available.\n");
        }
        String s=builder.toString();
        // Display the output
        logger.info(s);

        if (ClientController.getClientProgram()==null) {
            logger.info("You are currently not enrolled in any program. Please select a program to enroll in.\nEnter the Program ID to enroll in:");
            String programID = CustomizedScanners.scanNonEmptyString("ProgramID",new Scanner(System.in));

            // Find the selected program by ID
            Program selectedProgram = ClientController.findProgramById(programID);

            if (selectedProgram != null) {
                // Enroll the user in the selected program

                ClientController.clientEnrolledInProgram(selectedProgram);

                logger.info("You have successfully enrolled in: " + selectedProgram.getProgramTitle());
            } else {
                logger.info("Invalid Program ID. Please try again.");
            }
        } else {
            logger.info("You are already enrolled in a program. You cannot enroll in more than one program.");
        }
    }

    public static void trackPersonalFitness() {

        Program currentProgram = ClientController.getClientProgram();

        if(currentProgram==null) {
            logger.info("you are not enrolled in any program.");
            return;
        }
        else{
            // Get the client's progress in the current program
            Progress progress = Gym.getCurrentClient().getProgress();

            // Display program details
            StringBuilder builder = new StringBuilder();
            builder.append("You are enrolled in this program:\n");
            builder.append(currentProgram.toString()); // Show program details
            builder.append("Your Current Progress:\n");

            if (progress != null) {
                builder.append(progress.toString()); // Show progress details
            } else {
                builder.append("Progress data is not available.\n");
            }
            builder.append("Would you like to update Your Wight loss or your muscle building? (yes/No)");
             String s=builder.toString();
            // Output the client’s fitness information
            logger.info(s);
                String response= CustomizedScanners.scanNonEmptyString("Choice",new Scanner(System.in));

            assert response != null;
            if (response.equalsIgnoreCase("yes")) {
                double weightLoss=CustomizedScanners.scanInt("Wight Loss",new Scanner(System.in));
                double muscleBuilding=CustomizedScanners.scanInt("Muscle Building",new Scanner(System.in));
                ClientController.updateProgress(weightLoss,muscleBuilding);
            } else {
                logger.info("No updates made to your progress or activities.");
            }

        }
    }

    public static void programRatingView() {
        logger.info("===== Program Rating View =====\n");
        List<Program>completedPrograms=ClientController.getClientPrograms();
        if(completedPrograms.isEmpty()) {
            logger.info("No completed programs to be Rated.");
        }
        else{
            StringBuilder builder = new StringBuilder();
            for (Program program : completedPrograms) {
                builder.append(program).append("\n");
            }
            builder.append("Choose one to Rate (Enter the ID):\n");
            String programID = CustomizedScanners.scanNonEmptyString("ProgramID",new Scanner(System.in));
            Program selectedProgram = ClientController.findProgramById(programID);
            if (selectedProgram == null) {
                logger.info("There is no program with Such ID .");
            }
            else {
                int x;
                do{
               logger.info("Enter your rate in scale of 1 to 5 :");
               x=CustomizedScanners.scanInt("Rate",new Scanner(System.in));
               if(x<0||x>5) {
                continue;
               }
               ClientController.programRating(x);
               logger.info("Rated Successfully");
                }while(x==-1);
            }
        }
    }
    public static void giveFeedbackView() {
        String choice;
        do {
            logger.info("===== Feedback View =====\nWhat Type Of Feedback you want to Apply? (COMPLAINT/FEEDBACK)");
            choice = CustomizedScanners.scanNonEmptyString("Choice", new Scanner(System.in));

        }while(!Objects.requireNonNull(choice).equalsIgnoreCase("COMPLAINT") && !choice.equalsIgnoreCase("FEEDBACK"));
        logger.info("Please provide us with your feedback content.");
        String content=CustomizedScanners.scanNonEmptyString("Feedback Content",new Scanner(System.in));
        if(choice.equalsIgnoreCase("FEEDBACK")) {
            FeedbackController.addFeedback(new Feedback((Gym.getCurrentClient().getFirstName())+" "+Gym.getCurrentClient().getLastName(),content, FeedbackType.FEEDBACK));
        }
        else{
            FeedbackController.addFeedback(new Feedback((Gym.getCurrentClient().getFirstName())+" "+Gym.getCurrentClient().getLastName(),content, FeedbackType.COMPLAINT));
        }
    }
}
