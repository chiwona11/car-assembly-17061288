public enum BrakeSystem {
    MANDO("MANDO"),
    CONTINENTAL("CONTINENTAL"),
    BOSCH("BOSCH");

    private final String displayName;

    BrakeSystem(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
