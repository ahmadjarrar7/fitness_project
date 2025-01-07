package model;

import views.AdminView;

import java.util.logging.Logger;

public class Admin extends Person {
    public Admin(String firstName, String lastName, int id, String email) {
        super(firstName,lastName,id,email);
    }
    private static final Logger logger = Logger.getLogger(Admin.class.getName());
    public boolean addClient(Client client,Gym gym) {
     if(client!=null) {
         gym.addClient(client);
         return true;
     }
     else
         return false;
    }

    public boolean addInstructor(Instructor instructor,Gym gym) {
        if(instructor!=null) {
            gym.addInstructor(instructor);
            return true;
        }
        else
            return false;
    }


    public boolean approveOrDeactivateInstructor(Instructor instructor, Gym gym,boolean state) {
        return (gym.approveOrDeactivateInstructor(instructor,state));
    }

    public boolean approveOrDeactivateClient(Client client, Gym gym, boolean state) {
        return (gym.approveOrDeactivateClient(client,state));
    }
    public void approveContent(Content content) {
        content.approve();
    }

    public void rejectContent(Content content) {
        content.reject();
    }
}
