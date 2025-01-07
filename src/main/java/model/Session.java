package model;
import java.time.DayOfWeek;
import java.util.Random;

import static java.lang.String.valueOf;

public class Session {
    private DayOfWeek dayOfWeek;
    private String startTime; // Format "HH:mm"
    private String endTime;   // Format "HH:mm"
    private String sessionId;

    public Session(DayOfWeek dayOfWeek, String startTime, String endTime) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        Random random=new Random();
        sessionId=valueOf(random.nextInt());
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    @Override
    public String toString() {
        return "Session{" +
                "dayOfWeek=" + dayOfWeek +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +", Session id="+sessionId+'\''+
                '}';
    }

    public String getId() {
        return sessionId;
    }

    public void setDay(String day) {
        dayOfWeek=DayOfWeek.valueOf(day);
    }

    public void setStartTime(String startTime) {
        this.startTime=startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime=endTime;
    }
}
