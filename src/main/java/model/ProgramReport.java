package model;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class ProgramReport {
    private static final Logger logger = Logger.getLogger(ProgramReport.class.getName());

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
        StringBuilder s=new StringBuilder();
              s.append("Progress Report:");
              s.append("\n");
        // Loop through all clients to generate their individual progress
        for (Client client : clients) {
            s.append("Client: "); s.append(client.getFirstName()); s.append(client.getLastName());
            s.append("\n");
            s.append("Program: "); s.append(client.getProgram().getProgramTitle());
            s.append("\n");
            s.append("Progress: "); s.append(client.getProgress());
            s.append("\n");
            s.append("-------------------------------------------------");
        }
        String d=s.toString();
        logger.info(d);
    }
}



