public enum SteeringSystem {
    BOSCH("BOSCH"),
    MOBIS("MOBIS");

    private final String displayName;

    SteeringSystem(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
