package enumrations;

public enum ProgramRate {
    ONE_STAR(1, "★☆☆☆☆"),
    TWO_STARS(2, "★★☆☆☆"),
    THREE_STARS(3, "★★★☆☆"),
    FOUR_STARS(4, "★★★★☆"),
    FIVE_STARS(5, "★★★★★");

    private final int numericValue;
    private final String starRepresentation;

    ProgramRate(int numericValue, String starRepresentation) {
        this.numericValue = numericValue;
        this.starRepresentation = starRepresentation;
    }

    public int getNumericValue() {
        return numericValue;
    }

    public String getStarRepresentation() {
        return starRepresentation;
    }

    @Override
    public String toString() {
        return numericValue + " - " + starRepresentation;
    }

    // Static method to get a ProgramRate from a numeric value
    public static ProgramRate fromNumericValue(int value) {
        for (ProgramRate rate : ProgramRate.values()) {
            if (rate.numericValue == value) {
                return rate;
            }
        }
        throw new IllegalArgumentException("Invalid rating value. Please enter a value between 1 and 5.");
    }
}
