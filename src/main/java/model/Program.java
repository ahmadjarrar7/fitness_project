package model;

import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import enumrations.ProgramStatus;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

public class Program {
    private String programID;
    private String programTitle;
    private ProgramDuration programDuration;
    private ProgramDifficulty programDifficulty;
    private List<Session> sessions;
    private double price;
    private ProgramStatus status;
    public Program(String programID, String programTitle, ProgramDuration programDuration,  ProgramDifficulty programDifficulty) {
        this.programID = programID;
        this.programTitle = programTitle;
        this.programDuration = programDuration;
        this.programDifficulty = programDifficulty;
        this.sessions = new ArrayList<>();
        price=100.0;
        status=ProgramStatus.ACTIVE; // set the default to be Active
    }
    public ProgramStatus getStatus() {
        return status;
    }
    public void setStatus(ProgramStatus status) {
        this.status = status;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public String getProgramID() {
        return programID;
    }
    public void setProgramID(String programID) {
        this.programID = programID;
    }
    public String getProgramTitle() {
        return programTitle;
    }
    public void setProgramTitle(String programTitle) {
        this.programTitle = programTitle;
    }
    public ProgramDuration getProgramDuration() {
        return programDuration;
    }
    public void setProgramDuration(ProgramDuration programDuration) {
        this.programDuration = programDuration;
    }
    public ProgramDifficulty getProgramDifficulty() {
        return programDifficulty;
    }
    public void setProgramDifficulty(ProgramDifficulty programDifficulty) {
        this.programDifficulty = programDifficulty;
    }
    public List<Session> getSessions() {
        return sessions;
    }
    public void addSession(DayOfWeek dayOfWeek,String startTime,String endTime) {
        sessions.add(new Session(dayOfWeek,startTime,endTime));
    }

}
