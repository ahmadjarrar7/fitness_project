package model;

import java.util.ArrayList;
import java.util.List;

public class Instructor extends Person {
    private boolean state;
    private List<UserActivity> activities;

    public Instructor(String firstName, String lastName, int id, String email,boolean state) {
        super(firstName, lastName, id, email);
        this.state = state;
        activities = new ArrayList<>();
    }

    public Instructor() {
        activities = new ArrayList<>();
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public void addActivity(UserActivity x) {
        activities.add(x);
    }
    public Content createContent() {
     return null;
    }
    @Override
    public String toString() {
        return ("FirstName: " + this.getFirstName()+"LastName: "+this.getLastName()+"Email :"+this.getEmail()+"ID: "+this.getID()+"\n");
    }

    public List<UserActivity> getActivities() {
        return activities;
    }
}
