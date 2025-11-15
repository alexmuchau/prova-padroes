package prova.ex1;

public class StressTestingStrategy implements IRiskCalculation {

    @Override
    public String calculateRisk(FinancialContext context) {
        double marketCrashScenario = simulateMarketCrash(context);
        double liquidityCrisisScenario = simulateLiquidityCrisis(context);
        double extremeVolatilityScenario = simulateExtremeVolatility(context);

        double worstCaseScenario = Math.max(marketCrashScenario,
                                           Math.max(liquidityCrisisScenario, extremeVolatilityScenario));

        StringBuilder result = new StringBuilder();
        result.append("\n=== STRESS TESTING ANALYSIS ===\n");
        result.append(String.format("Portfolio Value: $%.2f\n", context.portfolioValue));
        result.append(String.format("Current Volatility: %.2f%%\n", context.volatility * 100));
        result.append(String.format("Time Horizon: %d days\n\n", context.timeHorizonDays));

        result.append("SCENARIO ANALYSIS:\n");
        result.append(String.format("1. Market Crash (-30%% drop):     Loss = $%.2f\n", marketCrashScenario));
        result.append(String.format("2. Liquidity Crisis:              Loss = $%.2f\n", liquidityCrisisScenario));
        result.append(String.format("3. Extreme Volatility (3x spike): Loss = $%.2f\n\n", extremeVolatilityScenario));

        result.append(String.format("WORST CASE SCENARIO LOSS: $%.2f\n", worstCaseScenario));
        result.append(String.format("Portfolio would retain: $%.2f (%.2f%% of original value)\n",
                                   context.portfolioValue - worstCaseScenario,
                                   ((context.portfolioValue - worstCaseScenario) / context.portfolioValue) * 100));
        result.append("Recommendation: Ensure adequate capital reserves for extreme scenarios.\n");

        return result.toString();
    }

    @Override
    public String getStrategyName() {
        return "Stress Testing";
    }

    private double simulateMarketCrash(FinancialContext context) {
        return context.portfolioValue * 0.30;
    }

    private double simulateLiquidityCrisis(FinancialContext context) {
        return context.portfolioValue * 0.25;
    }

    private double simulateExtremeVolatility(FinancialContext context) {
        double extremeVolatility = context.volatility * 3;
        double dailyVol = extremeVolatility / Math.sqrt(252);
        double timeAdjustedVol = dailyVol * Math.sqrt(context.timeHorizonDays);
        return context.portfolioValue * 2.33 * timeAdjustedVol; // 99% confidence
    }
}
