package model;

import enumrations.ProgramDifficulty;
import enumrations.ProgramDuration;
import enumrations.ProgramRate;
import enumrations.ProgramStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Program {
    private String programID;
    private String programTitle;
    private ProgramDuration programDuration;
    private ProgramDifficulty programDifficulty;
    private final List<Session> sessions;
    private double price;
    private ProgramStatus status;
    private String focusArea;
    private ProgramRate programRate;
    private Instructor instructor;
    public Program(String programID, String programTitle, ProgramDuration programDuration,  ProgramDifficulty programDifficulty) {
        this.programID = programID;
        this.programTitle = programTitle;
        this.programDuration = programDuration;
        this.programDifficulty = programDifficulty;
        this.sessions = new ArrayList<>();
        price=100.0;
        status=ProgramStatus.ACTIVE; // set the default to be Active
        focusArea="";
        programRate=null;
        instructor=null;
    }
    public Program(){
        this.sessions = new ArrayList<>();
        price=100.0;
        status=ProgramStatus.ACTIVE;
        focusArea="";
        programRate=null;
        instructor=null;

    }
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    public void setProgramRate(int x){
        programRate=ProgramRate.fromNumericValue(x);
    }
    public void setFocusArea(String focusArea) {
        this.focusArea = focusArea;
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
    public void addSession(Session session) {
        sessions.add(session);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Program Details:\n");
        sb.append("-----------------\n");
        sb.append("ID: ").append(programID).append("\n");
        sb.append("Title: ").append(programTitle).append("\n");
        sb.append("Duration: ").append(programDuration).append("\n");
        sb.append("Difficulty: ").append(programDifficulty).append("\n");
        sb.append("Price: $").append(String.format("%.2f", price)).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("FocusArea: ").append(focusArea).append("\n");

        sb.append("Sessions:\n");
        if (sessions.isEmpty()) {
            sb.append("  No sessions available.\n");
        } else {
            for (int i = 0; i < sessions.size(); i++) {
                sb.append("  Session ").append(i + 1).append(": ").append(sessions.get(i)).append("\n");
            }
        }

        return sb.toString();
    }

    public String getFocusArea() {
        return focusArea;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void removeSession(Session session) {
        sessions.removeIf(s -> Objects.equals(s.getId(), session.getId()));
    }

    public ProgramRate getProgramRate() {
        return programRate;
    }
}
