package views;

import java.util.logging.Logger;

public class AdminView {
    private static final Logger logger = Logger.getLogger(AdminView.class.getName());
    private AdminView(){}

    public static void adminView(){
        logger.info("=====Admin View=====\n1.Add Client\n2.Update Client\n3.Delete Client\n4.Add Instructor\n5.Update Instructor\n6.Delete Instructor\n7.Approve Instructor registration\n8.List User's Activity\n9.List Programs\n10.");
    }
}
