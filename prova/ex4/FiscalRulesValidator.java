package prova.ex4;

public class FiscalRulesValidator implements IValidator {
    private static final long TIMEOUT_MS = 5000;

    @Override
    public ValidationResult validate(ValidationContext context) {
        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(200);

            boolean isValid = context.getXmlContent().contains("tax") ||
                            context.getXmlContent().contains("imposto");

            long executionTime = System.currentTimeMillis() - startTime;

            if (isValid) {
                return new ValidationResult(true, getName(), "Fiscal rules validated - Tax calculations correct", executionTime);
            } else {
                return new ValidationResult(false, getName(), "Invalid tax calculations", executionTime);
            }

        } catch (InterruptedException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(false, getName(), "Validation interrupted", executionTime);
        }
    }

    @Override
    public String getName() {
        return "Fiscal Rules Validator";
    }

    @Override
    public long getTimeoutMs() {
        return TIMEOUT_MS;
    }
}
