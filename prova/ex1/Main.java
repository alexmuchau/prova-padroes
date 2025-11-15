package prova.ex1;

/**
 * QUESTÃO 1 - Implementação do Padrão Strategy
 *
 * Padrão Utilizado: STRATEGY PATTERN
 *
 * Justificativa:
 * O padrão Strategy foi escolhido porque o problema requer:
 * 1. Múltiplos algoritmos intercambiáveis (VaR, ES, Stress Testing)
 * 2. Troca dinâmica de algoritmos em tempo de execução
 * 3. Encapsulamento de cada algoritmo em sua própria classe
 * 4. Cliente não precisa conhecer detalhes de implementação
 *
 * Estrutura:
 * - IRiskCalculation (interface): Define o contrato para todas as estratégias
 * - ValueAtRiskStrategy, ExpectedShortfallStrategy, StressTestingStrategy: Implementações concretas
 * - FinancialContext: Dados compartilhados entre estratégias
 * - RiskAnalyzer: Contexto que usa as estratégias e permite troca dinâmica
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("QUESTÃO 1: SISTEMA DE ANÁLISE DE RISCO FINANCEIRO");
        System.out.println("Padrão Implementado: STRATEGY PATTERN");
        System.out.println("=".repeat(70));

        // Create financial context with parameters
        FinancialContext context = new FinancialContext(
            1_000_000.00,  // Portfolio value: $1,000,000
            0.95,          // Confidence level: 95%
            10,            // Time horizon: 10 days
            0.20,          // Volatility: 20% annual
            0.08           // Expected return: 8% annual
        );

        System.out.println("\n" + context);

        // Create the three different risk calculation strategies
        IRiskCalculation varStrategy = new ValueAtRiskStrategy();
        IRiskCalculation esStrategy = new ExpectedShortfallStrategy();
        IRiskCalculation stressStrategy = new StressTestingStrategy();

        // Create RiskAnalyzer with initial strategy (VaR)
        RiskAnalyzer analyzer = new RiskAnalyzer(varStrategy, context);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO: TROCA DINÂMICA DE ESTRATÉGIAS");
        System.out.println("=".repeat(70));

        // Analyze risk using Value at Risk strategy
        System.out.println("\nCurrent Strategy: " + analyzer.getCurrentStrategyName());
        String result1 = analyzer.analyzeRisk();
        System.out.println(result1);

        // Switch to Expected Shortfall strategy at runtime
        analyzer.setStrategy(esStrategy);
        String result2 = analyzer.analyzeRisk();
        System.out.println(result2);

        // Switch to Stress Testing strategy at runtime
        analyzer.setStrategy(stressStrategy);
        String result3 = analyzer.analyzeRisk();
        System.out.println(result3);

        // Demonstrate switching back to a previous strategy
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO: VOLTANDO A UMA ESTRATÉGIA ANTERIOR");
        System.out.println("=".repeat(70));
        analyzer.setStrategy(varStrategy);
        String result4 = analyzer.analyzeRisk();
        System.out.println(result4);
    }
}
