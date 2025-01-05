package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Gym {
    private List<Admin> admins;
    private List<Client> clients;
    private List<Instructor> instructors;
    private List<Program> programs;
    private ContentManagementSystem contentManagementSystem;
    public Gym() {
        admins = new ArrayList<>();
        clients=new ArrayList<>();
        instructors=new ArrayList<>();
        programs=new ArrayList<>();
        contentManagementSystem=new ContentManagementSystem();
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
    public Admin searchAdmin(int id) {
        for (Admin a : admins) {
            if(a.getID()==id){
                return a;
            }
        }
        return null;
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

    public void setPrograms(List<Program> programs) {
        this.programs = programs;
    }

    public void showMostPopularProgram() {
        Map<Program, Integer> enrollmentCount = new HashMap<>();

        // Count enrollments for each program
        for (Client client : clients) {
            Program program = client.getProgram();
            if (program != null) {
                enrollmentCount.put(program, enrollmentCount.getOrDefault(program, 0) + 1);
            }
        }
        List<Map.Entry<Program, Integer>> sortedPrograms = enrollmentCount.entrySet()
                .stream()
                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
                .toList();
        if (enrollmentCount.isEmpty()) {
            System.out.println("No clients are enrolled in any program.");
            return;
        }

        //Print programs and their enrollment counts
        System.out.println("************************************************\n");
        for (Map.Entry<Program, Integer> entry : sortedPrograms) {
            System.out.println(entry.getKey().getProgramTitle() + " - Enrollments: " + entry.getValue());
        }
        System.out.println("************************************************\n");

    }

    public void setClients(List<Client> clientList) {
        clients = clientList;
    }

    public List<Client> getClients() {
        return clients;
    }
    public void trackActiveAndCompletedPrograms() {
        // Track active programs
        List<Program> activePrograms = new ArrayList<>();
        List<Program> completedPrograms = new ArrayList<>();

        for (Client client : clients) {
            if (client.getProgram() != null) {
                Program program = client.getProgram();
                if (program.getStatus() == ProgramStatus.ACTIVE) {
                    activePrograms.add(program);
                } else if (program.getStatus() == ProgramStatus.COMPLETED) {
                    completedPrograms.add(program);
                }
            }
        }

        // Print active and completed programs
        System.out.println("Active Programs:");
        for (Program program : activePrograms) {
            System.out.println(program.getProgramTitle());
        }

        System.out.println("Completed Programs:");
        for (Program program : completedPrograms) {
            System.out.println(program.getProgramTitle());
        }
    }

    public List<Program> getPrograms() {
        return programs;
    }
}


