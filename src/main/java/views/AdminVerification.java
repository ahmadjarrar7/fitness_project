package views;

import model.Gym;

import java.util.Scanner;

import static views.MainView.logger;

public class AdminVerification {
     private AdminVerification() {
         super();
     }
     public static void adminVerification(Gym gym) {
         Scanner scanner = new Scanner(System.in);
         int adminId;
         logger.info("\n===== Fitness Management System =====\nEnter admin id:");
         while (!scanner.hasNextInt()) {
             logger.info("Invalid input. Please enter a number.");
         }
         adminId = scanner.nextInt();
         if(gym.searchAdmin(adminId)!=null) {
            logger.info("We have sent you a verification code at you email\nEnter your verification code:\n");

         }
         else {
             logger.info("Your account does not exist please try again");
         }



     }

}
