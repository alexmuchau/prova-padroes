package prova.ex4;

public class XmlSchemaValidator implements IValidator {
    private static final long TIMEOUT_MS = 2000;

    @Override
    public ValidationResult validate(ValidationContext context) {
        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(100);

            boolean isValid = context.getXmlContent().contains("<?xml");

            long executionTime = System.currentTimeMillis() - startTime;

            if (isValid) {
                return new ValidationResult(true, getName(), "XML schema is valid", executionTime);
            } else {
                return new ValidationResult(false, getName(), "Invalid XML schema", executionTime);
            }

        } catch (InterruptedException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(false, getName(), "Validation interrupted", executionTime);
        }
    }

    @Override
    public String getName() {
        return "XML Schema Validator";
    }

    @Override
    public long getTimeoutMs() {
        return TIMEOUT_MS;
    }
}
