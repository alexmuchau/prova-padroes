package prova.ex4;

public class DigitalCertificateValidator implements IValidator {
    private static final long TIMEOUT_MS = 3000;

    @Override
    public ValidationResult validate(ValidationContext context) {
        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(150);

            boolean isValid = context.getCertificate() != null &&
                            !context.getCertificate().isEmpty() &&
                            !context.getCertificate().contains("EXPIRED");

            long executionTime = System.currentTimeMillis() - startTime;

            if (isValid) {
                return new ValidationResult(true, getName(), "Certificate is valid and not revoked", executionTime);
            } else {
                return new ValidationResult(false, getName(), "Certificate is expired or revoked", executionTime);
            }

        } catch (InterruptedException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(false, getName(), "Validation interrupted", executionTime);
        }
    }

    @Override
    public String getName() {
        return "Digital Certificate Validator";
    }

    @Override
    public long getTimeoutMs() {
        return TIMEOUT_MS;
    }
}
