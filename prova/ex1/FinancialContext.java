package prova.ex1;

public class FinancialContext {
    public final double portfolioValue;
    public final double confidenceLevel;
    public final int timeHorizonDays;
    public final double volatility;
    public final double expectedReturn;

    public FinancialContext(double portfolioValue, double confidenceLevel,
                           int timeHorizonDays, double volatility, double expectedReturn) {
        this.portfolioValue = portfolioValue;
        this.confidenceLevel = confidenceLevel;
        this.timeHorizonDays = timeHorizonDays;
        this.volatility = volatility;
        this.expectedReturn = expectedReturn;
    }

    @Override
    public String toString() {
        return String.format("FinancialContext[Portfolio=$%.2f, Confidence=%.2f%%, " +
                           "Horizon=%d days, Volatility=%.2f%%, Expected Return=%.2f%%]",
                           portfolioValue, confidenceLevel * 100, timeHorizonDays,
                           volatility * 100, expectedReturn * 100);
    }
}
