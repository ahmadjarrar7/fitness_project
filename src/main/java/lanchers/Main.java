package lanchers;

import model.Gym;
import scanners.CustomizedScanners;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //Gym gym = new Gym();
        //int choice = CustomizedScanners.scanInt("CHOICE", new Scanner(System.in));
        Gym.initGymWithData();
        MenusHandler.mainMenuHandler();

   /*
    //mainView.displayMainMenu();
    try{
        EmailService sender=new EmailService();
        sender.sendEmail("khnj987@gmail.com");
    }catch(Exception e){
       e.printStackTrace();
    }**/
    } //wait man
}

