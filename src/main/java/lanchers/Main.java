package lanchers;

import MainClasses.Gym;
import views.MainView;

public class Main {
    public static void main(String[] args) {
        Gym gym = new Gym();
    MainView mainView = new MainView(gym);
    mainView.displayMainMenu();
    } //wait man
}

