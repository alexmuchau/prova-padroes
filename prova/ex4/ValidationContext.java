package prova.ex4;

import java.util.ArrayList;
import java.util.List;

public class ValidationContext {
    private final String documentNumber;
    private final String xmlContent;
    private final String certificate;
    private int failureCount;
    private boolean circuitBreakerTripped;
    private List<Runnable> rollbackActions;
    private List<ValidationResult> results;

    public ValidationContext(String documentNumber, String xmlContent, String certificate) {
        this.documentNumber = documentNumber;
        this.xmlContent = xmlContent;
        this.certificate = certificate;
        this.failureCount = 0;
        this.circuitBreakerTripped = false;
        this.rollbackActions = new ArrayList<>();
        this.results = new ArrayList<>();
    }

    public void addFailure() {
        failureCount++;
        if (failureCount >= 3) {
            circuitBreakerTripped = true;
        }
    }

    public void addRollbackAction(Runnable action) {
        rollbackActions.add(action);
    }

    public void executeRollback() {
        System.out.println("\n[ROLLBACK] Executing rollback actions...");
        for (int i = rollbackActions.size() - 1; i >= 0; i--) {
            rollbackActions.get(i).run();
        }
        rollbackActions.clear();
    }

    public void addResult(ValidationResult result) {
        results.add(result);
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public String getXmlContent() {
        return xmlContent;
    }

    public String getCertificate() {
        return certificate;
    }

    public int getFailureCount() {
        return failureCount;
    }

    public boolean isCircuitBreakerTripped() {
        return circuitBreakerTripped;
    }

    public List<ValidationResult> getResults() {
        return results;
    }

    public boolean hasFailures() {
        return failureCount > 0;
    }
}
