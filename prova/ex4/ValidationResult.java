package prova.ex4;

public class ValidationResult {
    private final boolean success;
    private final String validatorName;
    private final String message;
    private final long executionTimeMs;

    public ValidationResult(boolean success, String validatorName, String message, long executionTimeMs) {
        this.success = success;
        this.validatorName = validatorName;
        this.message = message;
        this.executionTimeMs = executionTimeMs;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getValidatorName() {
        return validatorName;
    }

    public String getMessage() {
        return message;
    }

    public long getExecutionTimeMs() {
        return executionTimeMs;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%dms)",
                           validatorName,
                           success ? "✓ PASSED" : "✗ FAILED",
                           message,
                           executionTimeMs);
    }
}
