package MainClasses;

public enum ProgramDifficulty {
    BEGINNER(1, "Suitable for individuals starting their fitness journey"),
    INTERMEDIATE(2, "For those with moderate fitness experience"),
    ADVANCED(3, "Challenging programs for experienced individuals");
    private final int level;
    private final String description;

    ProgramDifficulty(int level, String description) {
        this.level = level;
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name() + " (Level " + level + "): " + description;
    }
}
