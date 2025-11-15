package prova.ex4;

import java.util.HashSet;
import java.util.Set;

public class DatabaseValidator implements IValidator {
    private static final long TIMEOUT_MS = 4000;
    private static Set<String> database = new HashSet<>();

    @Override
    public ValidationResult validate(ValidationContext context) {
        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(120);

            String docNumber = context.getDocumentNumber();

            if (database.contains(docNumber)) {
                long executionTime = System.currentTimeMillis() - startTime;
                return new ValidationResult(false, getName(),
                    "Document number " + docNumber + " already exists in database", executionTime);
            }

            database.add(docNumber);
            System.out.println("  [DB] Document " + docNumber + " inserted into database");

            context.addRollbackAction(() -> {
                database.remove(docNumber);
                System.out.println("  [DB] Document " + docNumber + " removed from database");
            });

            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(true, getName(),
                "Document number is unique and inserted into database", executionTime);

        } catch (InterruptedException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            return new ValidationResult(false, getName(), "Validation interrupted", executionTime);
        }
    }

    @Override
    public String getName() {
        return "Database Validator";
    }

    @Override
    public long getTimeoutMs() {
        return TIMEOUT_MS;
    }

    public static void clearDatabase() {
        database.clear();
    }
}
