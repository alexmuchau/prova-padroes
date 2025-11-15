package prova.ex1;

public class ValueAtRiskStrategy implements IRiskCalculation {

    @Override
    public String calculateRisk(FinancialContext context) {
        double zScore = getZScore(context.confidenceLevel);
        double dailyVolatility = context.volatility / Math.sqrt(252); // Annualized to daily
        double timeAdjustedVolatility = dailyVolatility * Math.sqrt(context.timeHorizonDays);

        double var = context.portfolioValue * zScore * timeAdjustedVolatility;

        StringBuilder result = new StringBuilder();
        result.append("\n=== VALUE AT RISK (VaR) CALCULATION ===\n");
        result.append(String.format("Portfolio Value: $%.2f\n", context.portfolioValue));
        result.append(String.format("Confidence Level: %.2f%%\n", context.confidenceLevel * 100));
        result.append(String.format("Time Horizon: %d days\n", context.timeHorizonDays));
        result.append(String.format("Volatility: %.2f%%\n", context.volatility * 100));
        result.append(String.format("\nCalculated VaR: $%.2f\n", var));
        result.append(String.format("Interpretation: With %.0f%% confidence, the portfolio will not lose " +
                                   "more than $%.2f over the next %d days.\n",
                                   context.confidenceLevel * 100, var, context.timeHorizonDays));

        return result.toString();
    }

    @Override
    public String getStrategyName() {
        return "Value at Risk (VaR)";
    }

    private double getZScore(double confidenceLevel) {
        if (confidenceLevel >= 0.99) return 2.33;
        if (confidenceLevel >= 0.95) return 1.65;
        return 1.28; // 90% confidence
    }
}
