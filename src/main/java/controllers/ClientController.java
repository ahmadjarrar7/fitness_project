package controllers;

import model.Client;
import model.Gym;
import model.Program;

import java.util.List;
import java.util.logging.Logger;

public class ClientController {
    private static final Logger logger = Logger.getLogger(ClientController.class.getName());
    private ClientController(){

    }

    public static void updateClient() {
        Client c= Gym.getCurrentClient();
        Gym.removeClient(c.getID());
        Gym.addClient(c);//adding the new one with the refreshed data
        logger.info("Client updated");
    }

    public static List<Program> listAllPrograms() {
        return Gym.getPrograms();
    }

    public static Program getClientProgram() {
        return(Gym.getCurrentClient().getProgram());
    }

    public static Program findProgramById(String programID) {
        for(Program p: Gym.getPrograms()) {
            if(p.getProgramID().equals(programID)) {
                return p;
            }
        }
        return null;
    }

    public static void clientEnrolledInProgram(Program selectedProgram) {
        Client c= Gym.getCurrentClient();
        Gym.removeClient(c.getID());
        c.setProgram(selectedProgram);
        Gym.addClient(c);
    }

    public static void updateProgress(double weightLoss,double muscleBuilding) {
        Gym.removeClient(Gym.getCurrentClient().getID());
        Gym.getCurrentClient().getProgress().setWeight(weightLoss);
        Gym.getCurrentClient().getProgress().setMuscleBuilding(muscleBuilding);
        Gym.addClient(Gym.getCurrentClient());
    }

    public static List<Program> getClientPrograms() {
        return Gym.getCurrentClient().getCompletedPrograms();
    }

    public static void programRating(int x) {
        Gym.removeClient(Gym.getCurrentClient().getID());
        Gym.getCurrentClient().getProgram().setProgramRate(x);
        Gym.addClient(Gym.getCurrentClient());
        Gym.addClient(Gym.getCurrentClient());
    }
}
