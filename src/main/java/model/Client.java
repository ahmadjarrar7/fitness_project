package model;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Client extends Person{
    private final List<UserActivity> activities = new ArrayList<>();
    private Program program;
    private Progress progress;
    private int age;
    private String fitnessGoals;
    private String dietaryPreferences;
    private static final Logger logger = Logger.getLogger(Client.class.getName());
    private static final List<Program> completedPrograms=new ArrayList<>();
    public Client(String firstName, String lastName, int id,String email) {
        super(firstName, lastName, id, email);
        program = null;
        progress = null;
        age =0;
        fitnessGoals = "";
        dietaryPreferences = "";

    }

    public Client() {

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


    public void setProgram(Program program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return String.format("""
        Client Profile:
        ----------------------------
        First Name: %s
        Last Name: %s
        Email: %s
        ID: %s
        Fitness Goals: %s
        Dietary Preferences: %s
        """,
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

    public void addCompleteProgram(Program program2) {
        completedPrograms.add(program2);
    }
}
