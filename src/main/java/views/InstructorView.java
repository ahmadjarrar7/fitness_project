package views;

import controllers.InstructorController;
import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import model.Program;
import model.Session;
import scanners.CustomizedScanners;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class InstructorView {
    private static final Logger logger = Logger.getLogger(InstructorView.class.getName());
    private static String programId;
    private static String programTitle;
    private static String focusArea;
    private static ProgramDuration programDuration;
    private static ProgramDifficulty programDifficulty;
    private static double price;

    private InstructorView(){
    }

    public static void instructorView() {
        logger.info("=====Instructor View=====\n1.Create a Program\n2.Update a Program\n3.Delete a Program\n4.setup a schedule for sessions\n5.Messaging your clients\n6.Uploading a content\n7.progress report for clients\n8.Back");
    }

    public static void createProgramView() {
        logger.info("=====Creation Program=====\n");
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
        }while(choice>6||choice<=0);

        switch (choice) {
            case 1:
                programDuration=ProgramDuration.ONE_WEEK;
                break;
                case 2:
                    programDuration=ProgramDuration.TWO_WEEKS;
                    break;
                    case 3:
                        programDuration=ProgramDuration.ONE_MONTH;
                        break;
                        case 4:
                            programDuration=ProgramDuration.THREE_MONTHS;
                            break;
                            case 5:
                                programDuration=ProgramDuration.SIX_MONTHS;
                                break;
                                case 6:
                                    programDuration=ProgramDuration.ONE_YEAR;
                                    break;
                                    default:
                                        logger.warning("Invalid choice");
        }
        logger.info("Program Duration choose the number of your choice:\n1.BEGINNER\n2.INTERMEDIATE\n3.ADVANCED\n");
        int choice1;
        do{
            choice1 = CustomizedScanners.scanInt("Choice", new Scanner(System.in));
        }while(choice1>3||choice1<=0);
        switch (choice1) {
            case 1:
                programDifficulty=ProgramDifficulty.BEGINNER;
                break;
                case 2:
                    programDifficulty=ProgramDifficulty.INTERMEDIATE;
                    break;
                    case 3:
                        programDifficulty=ProgramDifficulty.ADVANCED;
                        break;
                        default:
                            logger.warning("Invalid choice");
        }
        do {
            price = CustomizedScanners.scanInt("$$Price$$", new Scanner(System.in));
        }while(price==-1);
        Program p=new Program(programId,programTitle,programDuration,programDifficulty);
        p.setPrice(price);
        InstructorController.setProgram(p);
    }

    public static void updateProgramView() {
        logger.info("=====Update Program View=====");

    }
}
