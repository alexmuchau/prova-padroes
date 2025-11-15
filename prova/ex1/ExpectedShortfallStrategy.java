package prova.ex1;

public class ExpectedShortfallStrategy implements IRiskCalculation {

    @Override
    public String calculateRisk(FinancialContext context) {
        double zScore = getZScore(context.confidenceLevel);
        double dailyVolatility = context.volatility / Math.sqrt(252);
        double timeAdjustedVolatility = dailyVolatility * Math.sqrt(context.timeHorizonDays);

        double var = context.portfolioValue * zScore * timeAdjustedVolatility;
        double es = var * 1.3; // Simplified: ES is approximately 30% higher than VaR

        StringBuilder result = new StringBuilder();
        result.append("\n=== EXPECTED SHORTFALL (ES/CVaR) CALCULATION ===\n");
        result.append(String.format("Portfolio Value: $%.2f\n", context.portfolioValue));
        result.append(String.format("Confidence Level: %.2f%%\n", context.confidenceLevel * 100));
        result.append(String.format("Time Horizon: %d days\n", context.timeHorizonDays));
        result.append(String.format("Volatility: %.2f%%\n", context.volatility * 100));
        result.append(String.format("\nCalculated VaR: $%.2f\n", var));
        result.append(String.format("Expected Shortfall: $%.2f\n", es));
        result.append(String.format("Interpretation: If losses exceed the VaR threshold (%.0f%% confidence), " +
                                   "the expected average loss would be $%.2f over %d days.\n",
                                   context.confidenceLevel * 100, es, context.timeHorizonDays));
        result.append("ES provides better insight into tail risk than VaR alone.\n");

        return result.toString();
    }

    @Override
    public String getStrategyName() {
        return "Expected Shortfall (ES/CVaR)";
    }

    private double getZScore(double confidenceLevel) {
        if (confidenceLevel >= 0.99) return 2.33;
        if (confidenceLevel >= 0.95) return 1.65;
        return 1.28; // 90% confidence
    }
}
