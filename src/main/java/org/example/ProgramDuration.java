package org.example;

public enum ProgramDuration {
    ONE_WEEK(7),
    TWO_WEEKS(14),
    ONE_MONTH(30),
    THREE_MONTHS(90),
    SIX_MONTHS(180),
    ONE_YEAR(365);

    private final int days;

    ProgramDuration(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    @Override
    public String toString() {
        switch (this) {
            case ONE_WEEK:
                return "1 Week";
            case TWO_WEEKS:
                return "2 Weeks";
            case ONE_MONTH:
                return "1 Month";
            case THREE_MONTHS:
                return "3 Months";
            case SIX_MONTHS:
                return "6 Months";
            case ONE_YEAR:
                return "1 Year";
            default:
                return "Unknown Duration";
        }
    }
}
