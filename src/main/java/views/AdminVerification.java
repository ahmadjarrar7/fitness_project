package views;

import MainClasses.Gym;

import java.util.Scanner;

import static views.MainView.logger;

public class AdminVerification {

     public static void adminVerification(Gym gym) {
         Scanner scanner = new Scanner(System.in);
         int adminId;
         do {
             logger.info("\n===== Fitness Management System =====");
         }while(scanner.hasNextInt());
         adminId = scanner.nextInt();

     }

}
