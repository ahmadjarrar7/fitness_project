package org.example;

public class Client extends Person{
    private boolean state;
    public Client(String firstName, String lastName, int id,String email,boolean state) {
        super(firstName, lastName, id, email);
        this.state = state;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }
    @Override
    public String toString() {
        return ("FirstName: " + this.getFirstName());
    }
}
