package views;

import controllers.InstructorController;
import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import lanchers.MenusHandler;
import model.Gym;
import model.Program;
import model.Session;
import scanners.CustomizedScanners;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static controllers.InstructorController.getSessionsSchedule;

public class InstructorView {
    private static final Logger logger = Logger.getLogger(InstructorView.class.getName());
    private static ProgramDuration programDuration;
    private static ProgramDifficulty programDifficulty;
    private static final String TIME_PATTERN = "^([01]\\d|2[0-3]):[0-5]\\d$"; // Regex for "HH:mm" format

    private InstructorView(){
    }

    public static void instructorView() {
        logger.info("=====Instructor View=====\n1.Create a Program\n2.Update a Program\n3.Delete a Program\n4.setup a schedule for sessions\n5.Messaging your clients\n6.Uploading a content\n7.progress report for clients\n8.Back");
    }

    public static void createProgramView() {
        double price;
        String focusArea;
        String programTitle;
        String programId;
        logger.info("=====Creation Program=====\n");
        if(InstructorController.checkForExistingProgram()){
            logger.info("There is already an existing project");
        }
        else {
            do {
                programId = CustomizedScanners.scanNonEmptyString("Program ID", new Scanner(System.in));
            } while (programId == null);
            do {
                programTitle = CustomizedScanners.scanNonEmptyString("Program Title", new Scanner(System.in));
            } while (programTitle == null);
            do {
                focusArea = CustomizedScanners.scanNonEmptyString("Focus Area", new Scanner(System.in));
            } while (focusArea == null);
            logger.info("Program Duration choose the number of your choice:\n1.One_Week\n2.Two_Weeks\n3.One_Month\n4.Three_Months\n5.Six_Months\n6.One_Year\n");
            int choice;
            do {
                choice = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
            } while (choice > 6 || choice <= 0);

            switch (choice) {
                case 1:
                    programDuration = ProgramDuration.ONE_WEEK;
                    break;
                case 2:
                    programDuration = ProgramDuration.TWO_WEEKS;
                    break;
                case 3:
                    programDuration = ProgramDuration.ONE_MONTH;
                    break;
                case 4:
                    programDuration = ProgramDuration.THREE_MONTHS;
                    break;
                case 5:
                    programDuration = ProgramDuration.SIX_MONTHS;
                    break;
                case 6:
                    programDuration = ProgramDuration.ONE_YEAR;
                    break;
                default:
                    logger.warning("Invalid choice");
            }
            logger.info("Program Duration choose the number of your choice:\n1.BEGINNER\n2.INTERMEDIATE\n3.ADVANCED\n");
            int choice1;
            do {
                choice1 = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
            } while (choice1 > 3 || choice1 <= 0);
            switch (choice1) {
                case 1:
                    programDifficulty = ProgramDifficulty.BEGINNER;
                    break;
                case 2:
                    programDifficulty = ProgramDifficulty.INTERMEDIATE;
                    break;
                case 3:
                    programDifficulty = ProgramDifficulty.ADVANCED;
                    break;
                default:
                    logger.warning("Invalid choice");
            }
            do {
                price = CustomizedScanners.scanInt("$$Price$$", new Scanner(System.in));
            } while (price == -1);
            Program p = new Program(programId, programTitle, programDuration, programDifficulty);
            p.setPrice(price);
            InstructorController.setProgram(p);
        }
    }

    public static void updateProgramView() {
        logger.info("=====Update Program View=====");
        if(!InstructorController.checkForExistingProgram()){
           logger.info("There is no Existing program that registered in your Name Sir!");
        }
        else{
            logger.info("Your Program details as below :\n"+InstructorController.getProgram());
            MenusHandler.updateProgramHandler();
        }

    }

    public static void deleteProgramView() {
        if(InstructorController.checkForExistingProgram()){
            InstructorController.deleteProgram();
        }
    }

    public static void setupScheduleView() {
        logger.info("=====Setup Schedule View=====");
        if(InstructorController.checkForExistingProgram()){

            StringBuilder builder=new StringBuilder();
            List<Session>sessions = InstructorController.getSessionsSchedule();
            for(Session s: sessions){
                builder.append(s);
                builder.append("\n");
            }
            String s= builder.toString();
            logger.info(s);
            logger.info("Do you want to Update or Add a Session?(1 for Update,2 for Add)");
            String input;
            do{
            input=CustomizedScanners.scanNonEmptyString("Choice",new Scanner(System.in));
            }while(!(Objects.equals(input, "1") || Objects.equals(input, "2")));
            if(Objects.equals(input, "1")){
                logger.info("Enter Session ID:");
                String id=CustomizedScanners.scanNonEmptyString("ID",new Scanner(System.in));
                Session session=InstructorController.searchSessionById(id);
                if(session==null){
                    logger.info("Wrong ID, No Session with Such ID");
                }
                else{
                    updateSession(session);
                    InstructorController.updateSession(session);
                }
            }
            else{
                logger.info("write a day:");
               String day=checkForValidateInputDay();
               logger.info("write Start Time in (HH:mm):");
                String startTime =checkForValidInputTime();
                logger.info("write End Time in (HH:mm):");
                String endTime =checkForValidInputTime();
                InstructorController.addSession(new Session(DayOfWeek.valueOf(day),startTime,endTime));
            }

        }
        else{
            logger.warning("there is no Program registered in your Name sir!");
        }

    }

    private static void updateSession(Session session) {
        logger.info("Choose what to change by it is number\n1.The Day\n2.Start Time\n3.End Time");
        String choice;
        do {
            choice = CustomizedScanners.scanNonEmptyString("choice", new Scanner(System.in));
        }while(choice==null||Integer.parseInt(choice)>3||Integer.parseInt(choice)<0);
        switch (choice){
            case "1" :
                logger.info("write a day:");
                String day=checkForValidateInputDay();
                session.setDay(day);
                break;
            case "2":
                logger.info("write First Time in (HH:mm):");
                String startTime =checkForValidInputTime();
                session.setStartTime(startTime);
                break;
            case "3" :
                logger.info("write End Time in (HH:mm):");
                String endTime =checkForValidInputTime();
                session.setEndTime(endTime);
                break;
            default:
                logger.info("invalid choice!");
        }

    }
    public static String checkForValidateInputDay() throws IllegalArgumentException{
        String validDay=null;
        do{
        String dayInput = Objects.requireNonNull(CustomizedScanners.scanNonEmptyString("Day Of The Week ", new Scanner(System.in))).trim().toUpperCase();
        try {
            // Convert the input to a DayOfWeek enum
            validDay = String.valueOf(DayOfWeek.valueOf(dayInput));
        } catch (IllegalArgumentException e) {
            // Handle invalid input
            logger.warning("Invalid day. Please enter a valid day of the week (e.g., MONDAY, TUESDAY, etc.).");
        }

    } while (validDay == null);
        return validDay;
    }
    public static String checkForValidInputTime(){
        String time=null;
        Pattern pattern = Pattern.compile(TIME_PATTERN);

        do {
            time = CustomizedScanners.scanNonEmptyString("Time",new Scanner(System.in));
            Matcher matcher = pattern.matcher(time);

            if (matcher.matches()) {
                return time; // Return the valid time
            } else {
                logger.warning("Invalid time format. Please enter the time in HH:mm format (e.g., 09:30, 23:45).");
            }
        } while (time==null);
        return time;
    }

    public static void messageYourClients() {
        logger.info("=====Messaging your clients=====");
        InstructorController.listAllOfMyClients();
    }
}
