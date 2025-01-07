package model;

import lanchers.MenusHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Client extends Person{
    private boolean state;
    private List<UserActivity> activities;
    private Program program;
    private Progress progress;
    private int age;
    private String fitnessGoals;
    private String dietaryPreferences;
    private static final Logger logger = Logger.getLogger(Client.class.getName());
    private static List<Program> completedPrograms;
    public Client(String firstName, String lastName, int id,String email,boolean state) {
        super(firstName, lastName, id, email);
        this.state = state;
        activities = new ArrayList<>();
        program = null;
        progress = null;
        age =0;
        fitnessGoals = "";
        dietaryPreferences = "";
        completedPrograms = new ArrayList<>();
    }
    public void addCompletedProgram(Program program) {
        completedPrograms.add(program);
    }
    public List<Program> getCompletedPrograms() {
        return completedPrograms;
    }
    public void setProgress(Progress progress) {
        if(program!=null) {
            this.progress = progress;
        }
        else{
            this.progress = null;
            logger.warning("you don't have a program yet!");
        }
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
        return String.format("Client Profile:\n----------------------------\n" + " " +
                        "First Name: %s\n" +
                        " " +
                        "Last Name: %s\n" +
                        " " +
                        "Email: %s\n" +
                        " " +
                        "ID: %s\n" +
                        " " +
                        "Fitness Goals: %s\n" +
                        " " +
                        "Dietary Preferences: %s\n",
                this.getFirstName(),
                this.getLastName(),
                this.getEmail(),
                this.getID(),
                this.getFitnessGoals(),
                this.getDietaryPreferences());    }

    public String getDietaryPreferences() {
        return dietaryPreferences;
    }

    public String getFitnessGoals() {
        return fitnessGoals;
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

    public List<UserActivity> getActivities() {
        return activities;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) {
        age = newAge;
    }

    public void setFitnessGoals(String newFitnessGoals) {
        fitnessGoals = newFitnessGoals;
    }

    public void setDietaryPreferences(String newDietaryPreferences) {
        dietaryPreferences = newDietaryPreferences;
    }
}
