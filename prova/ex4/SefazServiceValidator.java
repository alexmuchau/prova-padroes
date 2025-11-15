package prova.ex4;

public class SefazServiceValidator implements IValidator {
    private static final long TIMEOUT_MS = 6000;
    private boolean simulateFailure;

    public SefazServiceValidator() {
        this.simulateFailure = false;
    }

    public SefazServiceValidator(boolean simulateFailure) {
        this.simulateFailure = simulateFailure;
    }

    @Override
    public ValidationResult validate(ValidationContext context) {
        long startTime = System.currentTimeMillis();

        try {
            System.out.println("  [SEFAZ] Connecting to SEFAZ service...");
            Thread.sleep(300);

            if (simulateFailure) {
                long executionTime = System.currentTimeMillis() - startTime;
                return new ValidationResult(false, getName(),
                    "SEFAZ service rejected the document", executionTime);
            }

            boolean isValid = context.getDocumentNumber() != null &&
                            !context.getDocumentNumber().isEmpty();

            long executionTime = System.currentTimeMillis() - startTime;

            if (isValid) {
                return new ValidationResult(true, getName(),
                    "Document approved by SEFAZ service", executionTime);
            } else {
                return new ValidationResult(false, getName(),
                    "SEFAZ service validation failed", executionTime);
            }

        } catch (InterruptedException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(false, getName(), "SEFAZ service timeout", executionTime);
        }
    }

    @Override
    public String getName() {
        return "SEFAZ Service Validator";
    }

    @Override
    public long getTimeoutMs() {
        return TIMEOUT_MS;
    }
}
