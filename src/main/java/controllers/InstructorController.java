package controllers;

import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import model.*;
import scanners.CustomizedScanners;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Logger;
public class InstructorController {
    private static final Logger logger = Logger.getLogger(InstructorController.class.getName());
    private InstructorController(){

    }
    public static void setProgram(Program program){
        Instructor instructor =Gym.getCurrentInstructor();
        program.setInstructor(instructor);
        Gym.addProgram(program);
        logger.info("Program set.");
    }

    public static boolean checkForExistingProgram() {
        List<Instructor> instructors=new ArrayList<>();
        for(Program p:Gym.getPrograms()){
            instructors.add(p.getInstructor());
        }
        for(Instructor i:instructors){
            if(i.equals(Gym.getCurrentInstructor())){
                return true;
            }
        }
        return false;
    }
    public static Program getProgram(){
        Instructor instructor =Gym.getCurrentInstructor();
        for(Program p:Gym.getPrograms()){
            if(p.getInstructor().equals(instructor)){
                return p;
            }
        }
        return null;
    }

    public static void updateProgram(int choice) {
        Program p=getProgram();
        assert p!=null;
        switch (choice){
            case 1:
                String programID= CustomizedScanners.scanNonEmptyString("ProgramID",new Scanner(System.in));
               p.setProgramID(programID);
               break;
            case 2:
                String programTitle=CustomizedScanners.scanNonEmptyString("Program Title",new Scanner(System.in));
                p.setProgramTitle(programTitle);
                break;
            case 3:
                String focusArea=CustomizedScanners.scanNonEmptyString("Focus Area",new Scanner(System.in));
                p.setFocusArea(focusArea);
                break;
            case 4:
                logger.info("Program Duration choose the number of your choice:\n1.One_Week\n2.Two_Weeks\n3.One_Month\n4.Three_Months\n5.Six_Months\n6.One_Year\n");
                int choice2;
                do {
                    choice2 = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
                } while (choice2 > 6 || choice2 <= 0);
                switch (choice2) {
                    case 1:
                        p.setProgramDuration(ProgramDuration.ONE_WEEK);
                        break;
                    case 2:
                        p.setProgramDuration(ProgramDuration.TWO_WEEKS);
                        break;
                    case 3:
                        p.setProgramDuration(ProgramDuration.ONE_MONTH);
                        break;
                    case 4:
                        p.setProgramDuration(ProgramDuration.THREE_MONTHS);
                        break;
                    case 5:
                        p.setProgramDuration(ProgramDuration.SIX_MONTHS);
                        break;
                    case 6:
                        p.setProgramDuration(ProgramDuration.ONE_YEAR);
                        break;
                    default:
                        logger.warning("Invalid choice");
                }
                break;
            case 5: logger.info("Program Duration choose the number of your choice:\n1.BEGINNER\n2.INTERMEDIATE\n3.ADVANCED\n");
                int choice1;
                do {
                    choice1 = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
                } while (choice1 > 3 || choice1 <= 0);
                switch (choice1) {
                    case 1:
                       p.setProgramDifficulty(ProgramDifficulty.BEGINNER);
                        break;
                    case 2:
                        p.setProgramDifficulty(ProgramDifficulty.INTERMEDIATE);
                        break;
                    case 3:
                        p.setProgramDifficulty(ProgramDifficulty.ADVANCED);
                        break;
                    default:
                        logger.warning("Invalid choice");
                }
                break;
            case 6:
                double price=CustomizedScanners.scanInt("price",new Scanner(System.in));
                p.setPrice(price);
                break;
            default:
                logger.info("invalid message!!");

        }
        setProgram(p);
    }

    public static void deleteProgram() {
        Gym.removeProgram(getProgram());
        logger.info("Program set.");
    }

    public static List<Session> getSessionsSchedule() {
        return Objects.requireNonNull(getProgram()).getSessions();
    }

    public static Session searchSessionById(String id) {
        for(Session s: Objects.requireNonNull(getProgram()).getSessions()){
            if(s.getId().equals(id)){
                return s;
            }
        }
        return null;
    }

    public static void updateSession(Session session) {
        removeSession(session);
        Objects.requireNonNull(getProgram()).addSession(session);
        logger.info("Session Updated");
    }

    private static void removeSession(Session session) {
        Program p= getProgram();
        deleteProgram();
        assert p != null;
        p.removeSession(session);
        Gym.addProgram(p);
    }

    public static void addSession(Session session) {
        Objects.requireNonNull(getProgram()).addSession(session);
        logger.info("Session Added");
    }


    public static List<Client> listAllOfMyClients() {
         int count=1;
         List<Client> clients=new ArrayList<>();
         for(Client c:Gym.getClients()){
             if(c.getProgram().equals(getProgram())){
                 clients.add(c);
             }
         }
         StringBuilder builder=new StringBuilder();
         for(Client c:clients){
             builder.append(count).append(". ");
             builder.append(c);
             builder.append("\n");
             count++;
         }
         String s=builder.toString();
         logger.info(s);
         return clients;
    }

    public static void addProgress(Client c,Progress progress) {
        Gym.removeClient(c.getID());
        c.setProgress(progress);
        Gym.addClient(c);
    }
}
