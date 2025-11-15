package prova.ex4;

import java.util.ArrayList;
import java.util.List;

public class ValidationChain {
    private List<IValidator> validators;
    private List<Integer> conditionalValidators;

    public ValidationChain() {
        this.validators = new ArrayList<>();
        this.conditionalValidators = new ArrayList<>();
    }

    public void addValidator(IValidator validator) {
        validators.add(validator);
    }

    public void addConditionalValidator(IValidator validator) {
        conditionalValidators.add(validators.size());
        validators.add(validator);
    }

    public boolean validate(ValidationContext context) {
        System.out.println("\n[CHAIN] Starting validation chain...");
        System.out.println("[CHAIN] Total validators: " + validators.size());
        System.out.println("[CHAIN] Circuit breaker threshold: 3 failures\n");

        boolean allPassed = true;

        for (int i = 0; i < validators.size(); i++) {
            if (context.isCircuitBreakerTripped()) {
                System.out.println("\n[CIRCUIT BREAKER] Tripped after " + context.getFailureCount() +
                                 " failures - Stopping validation chain");
                context.executeRollback();
                return false;
            }

            IValidator validator = validators.get(i);

            if (conditionalValidators.contains(i) && context.hasFailures()) {
                System.out.println("[SKIP] " + validator.getName() +
                                 " (conditional - skipped due to previous failures)");
                continue;
            }

            System.out.println("\n[VALIDATING] " + validator.getName() + "...");

            ValidationResult result = validator.validate(context);
            context.addResult(result);

            System.out.println(result);

            if (!result.isSuccess()) {
                context.addFailure();
                allPassed = false;
                System.out.println("[FAILURE COUNT] " + context.getFailureCount() + "/3");
            }
        }

        if (!allPassed && !context.isCircuitBreakerTripped()) {
            System.out.println("\n[VALIDATION] Some validations failed - Executing rollback");
            context.executeRollback();
        } else if (allPassed) {
            System.out.println("\n[SUCCESS] All validations passed!");
        }

        return allPassed;
    }

    public void printSummary(ValidationContext context) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VALIDATION SUMMARY");
        System.out.println("=".repeat(70));

        int passed = 0;
        int failed = 0;

        for (ValidationResult result : context.getResults()) {
            if (result.isSuccess()) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Total Validations: " + context.getResults().size());
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Circuit Breaker: " + (context.isCircuitBreakerTripped() ? "TRIPPED" : "OK"));
        System.out.println("=".repeat(70));
    }
}
