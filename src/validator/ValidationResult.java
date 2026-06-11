public class ValidationResult {
    private final boolean passed;
    private final String message;

    private ValidationResult(boolean passed, String message) {
        this.passed = passed;
        this.message = message;
    }

    public static ValidationResult pass() {
        return new ValidationResult(true, "자동차 부품 조합 테스트 결과 : PASS");
    }

    public static ValidationResult fail(String message) {
        return new ValidationResult(false, message);
    }

    public boolean isPassed() { return passed; }
    public String getMessage() { return message; }
}
