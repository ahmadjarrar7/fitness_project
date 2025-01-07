package model;

import enumrations.Attendance;
import enumrations.CompletionRate;

public class Progress {
    private Attendance attendance;
    private CompletionRate completionRate;
    private double weightLoss;
    private double muscleBuilding;
    public Attendance getAttendance() {
        return attendance;
    }
    public void setAttendance(Attendance attendance) {
        this.attendance = attendance;
    }
    public CompletionRate getCompletionRate() {
        return completionRate;
    }
    public void setCompletionRate(CompletionRate completionRate) {
        this.completionRate = completionRate;
    }
    public double getWeight() {
        return weightLoss;
    }
    public void setWeight(double weight) {
        this.weightLoss = weight;
    }
    public double getMuscleBuilding() {
        return muscleBuilding;
    }
    public void setMuscleBuilding(double muscleBuilding) {
        this.muscleBuilding = muscleBuilding;
    }
    @Override
    public String toString() {
        return "Attendance: " + attendance + "\nCompletion Rate: " + completionRate+ "\nWeight loss in Kg: " + weightLoss+ "\nMuscle Building in Kg: " + muscleBuilding;
    }
}
