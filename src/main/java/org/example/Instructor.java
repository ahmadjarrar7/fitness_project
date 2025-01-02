package org.example;

public class Instructor extends Person {
    private boolean state;
    public Instructor(String firstName, String lastName, int id, String email,boolean state) {
        super(firstName, lastName, id, email);
        this.state = state;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }
}
