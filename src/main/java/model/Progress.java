package model;

import enumrations.Attendance;
import enumrations.CompletionRate;

public class Progress {
    private Attendance attendance;
    private CompletionRate completionRate;
    private double weightLoss=0;
    private double muscleBuilding=0;

    public void setAttendance(Attendance attendance) {
        this.attendance = attendance;
    }
    public void setCompletionRate(CompletionRate completionRate) {
        this.completionRate = completionRate;
    }

    public void setWeight(double weight) {
        this.weightLoss = weight;
    }

    public void setMuscleBuilding(double muscleBuilding) {
        this.muscleBuilding = muscleBuilding;
    }
    @Override
    public String toString() {
        return "Attendance: " + attendance + "\nCompletion Rate: " + completionRate+ "\nWeight loss in Kg: " + weightLoss+ "\nMuscle Building in Kg: " + muscleBuilding;
    }

    public double getWeightLoss() {
        return weightLoss;
    }

    public double getMuscleBuilding() {
        return muscleBuilding;
    }
}
