package prova.ex4;

/**
 * QUESTÃO 4 - Implementação do Padrão Chain of Responsibility
 *
 * Padrão Utilizado: CHAIN OF RESPONSIBILITY PATTERN
 *
 * Justificativa:
 * O padrão Chain of Responsibility foi escolhido porque o problema requer:
 * 1. Múltiplos validadores processando sequencialmente
 * 2. Cada validador tem responsabilidade específica
 * 3. Validações condicionais (validadores 3 e 5 só executam se anteriores passarem)
 * 4. Circuit breaker que interrompe cadeia após 3 falhas
 * 5. Capacidade de rollback para validadores que modificam dados
 * 6. Timeout individual para cada validador
 *
 * Estrutura:
 * - IValidator (interface): Contrato para todos os validadores
 * - XmlSchemaValidator: Valida schema XML contra XSD
 * - DigitalCertificateValidator: Valida certificado digital
 * - FiscalRulesValidator: Valida regras fiscais (condicional)
 * - DatabaseValidator: Valida duplicidade (com rollback)
 * - SefazServiceValidator: Valida com serviço SEFAZ (condicional)
 * - ValidationChain: Gerencia a cadeia e circuit breaker
 * - ValidationContext: Contexto compartilhado entre validadores
 * - ValidationResult: Resultado de cada validação
 *
 * Funcionalidades Implementadas:
 * ✓ 5 validadores especializados em cadeia
 * ✓ Circuit breaker (interrompe após 3 falhas)
 * ✓ Validadores condicionais (3 e 5 só executam se anteriores passarem)
 * ✓ Rollback automático (validador 4 remove inserção se posteriores falharem)
 * ✓ Timeout individual para cada validador
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("QUESTÃO 4: SISTEMA DE VALIDAÇÃO DE DOCUMENTOS FISCAIS (NF-e)");
        System.out.println("Padrão Implementado: CHAIN OF RESPONSIBILITY PATTERN");
        System.out.println("=".repeat(70));

        // Cenário 1: Todas as validações passam
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CENÁRIO 1: Documento Válido - Todas as Validações Passam");
        System.out.println("=".repeat(70));

        ValidationChain chain1 = new ValidationChain();
        chain1.addValidator(new XmlSchemaValidator());
        chain1.addValidator(new DigitalCertificateValidator());
        chain1.addConditionalValidator(new FiscalRulesValidator());
        chain1.addValidator(new DatabaseValidator());
        chain1.addConditionalValidator(new SefazServiceValidator());

        ValidationContext context1 = new ValidationContext(
            "NFe-12345",
            "<?xml version='1.0'?><nfe><tax>100</tax></nfe>",
            "CERT-VALID-2025"
        );

        boolean result1 = chain1.validate(context1);
        chain1.printSummary(context1);

        DatabaseValidator.clearDatabase();

        // Cenário 2: Circuit Breaker ativado (3 falhas)
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CENÁRIO 2: Circuit Breaker - 3 Falhas Consecutivas");
        System.out.println("=".repeat(70));

        ValidationChain chain2 = new ValidationChain();
        chain2.addValidator(new XmlSchemaValidator());
        chain2.addValidator(new DigitalCertificateValidator());
        chain2.addConditionalValidator(new FiscalRulesValidator());
        chain2.addValidator(new DatabaseValidator());
        chain2.addConditionalValidator(new SefazServiceValidator());

        ValidationContext context2 = new ValidationContext(
            "NFe-99999",
            "INVALID-XML",
            "CERT-EXPIRED"
        );

        boolean result2 = chain2.validate(context2);
        chain2.printSummary(context2);

        DatabaseValidator.clearDatabase();

        // Cenário 3: Validadores Condicionais Pulados + Rollback
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CENÁRIO 3: Validadores Condicionais Pulados + Rollback");
        System.out.println("=".repeat(70));

        ValidationChain chain3 = new ValidationChain();
        chain3.addValidator(new XmlSchemaValidator());
        chain3.addValidator(new DigitalCertificateValidator());
        chain3.addConditionalValidator(new FiscalRulesValidator());
        chain3.addValidator(new DatabaseValidator());
        chain3.addConditionalValidator(new SefazServiceValidator(true));

        ValidationContext context3 = new ValidationContext(
            "NFe-54321",
            "<?xml version='1.0'?><nfe><imposto>200</imposto></nfe>",
            "CERT-EXPIRED"
        );

        boolean result3 = chain3.validate(context3);
        chain3.printSummary(context3);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("BENEFÍCIOS DO PADRÃO CHAIN OF RESPONSIBILITY DEMONSTRADOS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Validadores especializados processam documento sequencialmente");
        System.out.println("✓ Circuit breaker interrompe cadeia após 3 falhas");
        System.out.println("✓ Validadores condicionais (3 e 5) só executam se anteriores passarem");
        System.out.println("✓ Rollback automático quando validações posteriores falham");
        System.out.println("✓ Timeout individual para cada validador");
        System.out.println("✓ Fácil adicionar/remover validadores da cadeia");
        System.out.println("✓ Cada validador desacoplado e com responsabilidade única");
        System.out.println("=".repeat(70));
    }
}
