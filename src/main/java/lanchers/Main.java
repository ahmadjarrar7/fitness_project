package lanchers;

import emailservices.EmailService;
import model.Gym;
import views.MainView;

import java.util.logging.Logger;


public class Main {
    public static void main(String[] args) {
        Gym gym = new Gym();
    MainView mainView = new MainView(gym);
    //mainView.displayMainMenu();
    try{
        EmailService sender=new EmailService();
        sender.sendEmail("khnj987@gmail.com");
    }catch(Exception e){
       e.printStackTrace();
    }
    } //wait man
}

