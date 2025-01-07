package scanners;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class CustomizedScanners {
    private static final Logger logger = Logger.getLogger(CustomizedScanners.class.getName());
    public static int scanInt(String type, Scanner scanner) {
        printScanMsg(type);
        try {
            return scanner.nextInt();
        } catch (InputMismatchException inputMismatchException) {
            scanner.next();
            printWarnMsg(type);
            return -1; // invalid value
        }
    }
    private static void printScanMsg(String type) {
        String scanMsg = "Enter " + type + " :";
        logger.info(scanMsg);
    }

    private static void printWarnMsg(String type) {
        String warnMsg = "invalid " + type + "! Please, enter valid one";
        logger.warning(warnMsg);
    }
    public static String scanNonEmptyString(String type, Scanner scanner) {
        printScanMsg(type);
        String scanString;
        scanString = scanner.nextLine();
        if (!scanString.isEmpty())
            return scanString;
        printWarnMsg(type);
        return null; // invalid value
    }
}
