package controllers;

import model.Admin;
import model.Client;
import model.Gym;
import model.Instructor;

public class Login {
    private Login () {

    }
    public static boolean loginAdmin(int id)  {
        Admin admin = Gym.searchAdmin(id);
        if(admin == null) {
            return false;
        }
        Gym.setCurrentAdmin(admin);
        return true;
    }
    public static boolean loginClient(int id)  {
        Client client = Gym.searchClient(id);
        if(client == null) {
            return false;
        }
        Gym.setCurrentClient(client);
        return true;
    }

    public static boolean loginInstructor(int i) {
        Instructor instructor= Gym.searchInstructor(i);
        if(instructor == null) {
            return false;
        }
        Gym.setCurrentInstructor(instructor);
        return true;
    }
}
