package org.example;

import io.cucumber.java.sl.In;

import java.util.ArrayList;
import java.util.List;

public class Gym {
    private List<Admin> admins;
    private List<Client> clients;
    private List<Instructor> instructors;
    private List<Program> programs;
    public Gym() {
        admins = new ArrayList<>();
        clients=new ArrayList<>();
        instructors=new ArrayList<>();
        programs=new ArrayList<>();
    }
    public boolean checkAdmin(Admin admin) {
        boolean found = false;
        for (Admin a : admins) {
            if (a.equals(admin)) {
                found = true;
                break;
            }
        }
        return found;
    }

    public void addClient(Client client) {
        clients.add(client);
    }

    public boolean checkClient(Client client) {
        for (Client c : clients) {
            if (c.equals(client)) {
                return true;
            }
        }
            return false;
        }

    public void addAdmin(Admin admin) {
        admins.add(admin);
    }

    public boolean checkClientActivation(Client client) {
        boolean active = false;
        for (Client c : clients) {
            if (c.equals(client)) {
                active = c.getState();
            }
        }
        return active;
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public boolean checkInstructorActivation(Instructor instructor) {
        boolean active = false;
        for (Instructor c : instructors) {
            if (c.equals(instructor)) {
                active = c.getState();
            }
        }
        return active;
    }

    public boolean approveOrDeactivateInstructor(Instructor instructor, boolean state) {
        for (Instructor d : instructors) {
            if (d.equals(instructor)) {
                d.setState(state);
                return d.getState();
            }
        }
        return !state;
    }

    public boolean approveOrDeactivateClient(Client client, boolean state) {
        for (Client c : clients) {
            if (c.equals(client)) {
                c.setState(state);
                return c.getState();
            }
        }
        return !state;
    }

    public void deleteClientAccount(Client client) {
        this.clients.remove(client);
    }

    public void deleteInstructorAccount(Instructor instructor) {
        this.instructors.remove(instructor);
    }

    public boolean checkInstructor(Instructor instructor) {
        for (Instructor d : instructors) {
            if (d.equals(instructor)) {
                return true;
            }
        }
        return false;
    }
}

