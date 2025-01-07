package Controllers;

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
}
