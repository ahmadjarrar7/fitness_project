package MainClasses;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProgramReport {

    public double calculateTotalRevenue(List<Client> clients) {
        Map<Program, Integer> programEnrollment = new HashMap<>();
        double totalRevenue = 0;
        for (Client client : clients) {
            Program program = client.getProgram();

            // Count the number of clients per program
            programEnrollment.put(program, programEnrollment.getOrDefault(program, 0) + 1);

            // Calculate total revenue (assuming a simple fee for the program)
            totalRevenue += program.getPrice();  // assuming Program has a method getProgramFee()
        }
        return totalRevenue;
    }
    public void generateReport(List<Client> clients) {
        System.out.println("Progress Report:");
        // Loop through all clients to generate their individual progress
        for (Client client : clients) {
            System.out.println("Client: " + client.getFirstName() + " " + client.getLastName());
            System.out.println("Program: " + client.getProgram().getProgramTitle());
            System.out.println("Progress: \n" + client.getProgress());  // Display progress (attendance + completion)
            System.out.println("-------------------------------------------------");
        }
    }
}



