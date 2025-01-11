package enumrations;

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
        return switch (this) {
            case ONE_WEEK -> "1 Week";
            case TWO_WEEKS -> "2 Weeks";
            case ONE_MONTH -> "1 Month";
            case THREE_MONTHS -> "3 Months";
            case SIX_MONTHS -> "6 Months";
            case ONE_YEAR -> "1 Year";
            default -> "Unknown Duration";
        };
    }
}
