package controllers;

import model.Gym;
import model.Instructor;
import model.Program;

import java.util.logging.Logger;

public class InstructorController {
    private static final Logger logger = Logger.getLogger(InstructorController.class.getName());
    private InstructorController(){

    }
    public static void setProgram(Program program){
        Instructor instructor =Gym.getCurrentInstructor();
        program.setInstructor(instructor);
        Gym.addProgram(program);
        logger.info("Program set");

    }
}
