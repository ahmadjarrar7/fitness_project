package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserActivity {
    private final int userId;
    private final String activityType;
    private final String activityDetails;
    private final String timestamp;
    public UserActivity(int userId, String activityType, String activityDetails) {
        this.userId = userId;
        this.activityType = activityType;
        this.activityDetails = activityDetails;
        this.timestamp = getCurrentTime();
    }
    private String getCurrentTime() {
        LocalDateTime now = LocalDateTime.now(); // Get current date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter); // Format to a readable string
    }
    @Override
    public String toString() {
        return "UserActivity{" +
                "userId=" + userId +
                ", activityType='" + activityType + '\'' +
                ", details='" + activityDetails + '\'' +
                ", Time=" + timestamp +
                '}'+"\n";
    }

}
