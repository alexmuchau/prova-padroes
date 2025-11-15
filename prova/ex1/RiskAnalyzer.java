package prova.ex1;

public class RiskAnalyzer {
    private IRiskCalculation strategy;
    private final FinancialContext financialContext;

    public RiskAnalyzer(IRiskCalculation strategy, FinancialContext financialContext) {
        this.strategy = strategy;
        this.financialContext = financialContext;
    }

    public void setStrategy(IRiskCalculation strategy) {
        System.out.println("\n>>> Switching to strategy: " + strategy.getStrategyName());
        this.strategy = strategy;
    }

    public String analyzeRisk() {
        if (strategy == null) {
            throw new IllegalStateException("No risk calculation strategy set!");
        }
        return strategy.calculateRisk(financialContext);
    }

    public String getCurrentStrategyName() {
        return strategy != null ? strategy.getStrategyName() : "No strategy set";
    }

    public FinancialContext getFinancialContext() {
        return financialContext;
    }
}
