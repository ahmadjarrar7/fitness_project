package model;

import java.util.ArrayList;
import java.util.List;

public class Client extends Person{
    private boolean state;
    private List<UserActivity> activities;
    private Program program;
    private Progress progress;
    public Client(String firstName, String lastName, int id,String email,boolean state) {
        super(firstName, lastName, id, email);
        this.state = state;
        activities = new ArrayList<>();
        program = null;
    }

    public void setProgress(Progress progress) {
        this.progress = progress;
    }

    public boolean getState() {
        return state;
    }

    public void setProgram(Program program) {
        this.program = program;
    }

    public void setState(boolean state) {
        this.state = state;
    }
    @Override
    public String toString() {
        return ("FirstName: " + this.getFirstName()+"LastName: "+this.getLastName()+"Email :"+this.getEmail()+"ID: "+this.getID()+"\n");
    }

    public void addActivity(UserActivity x) {
        activities.add(x);
    }

    public UserActivity getActivity(UserActivity activity) {
        for(UserActivity a : activities) {
            if(a.equals(activity)) {
                return activity;
            }
        }
        return null;
    }

    public Program getProgram() {
        return program;
    }

    public Progress getProgress() {
        return progress;
    }
}
