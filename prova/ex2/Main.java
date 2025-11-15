package prova.ex2;

/**
 * QUESTÃO 2 - Implementação do Padrão Adapter
 *
 * Padrão Utilizado: ADAPTER PATTERN
 *
 * Justificativa:
 * O padrão Adapter foi escolhido porque o problema requer:
 * 1. Integração entre interfaces incompatíveis (moderna vs legada)
 * 2. Conversão de formatos de dados (parâmetros limpos vs HashMap)
 * 3. Tradução de códigos (moedas: USD=1, EUR=2, BRL=3)
 * 4. Conversão bidirecional (requisição e resposta)
 * 5. Adicionar campos obrigatórios do legado (terminal_id, timestamp)
 *
 * Estrutura:
 * - TransactionProcessor (interface): Interface moderna que clientes querem usar
 * - LegacyBankingSystem (classe): Sistema legado com interface incompatível
 * - TransactionAdapter (adaptador): Faz a ponte entre moderno e legado
 * - TransactionResponse: Resposta moderna tipada
 * - LegacyResponse: Wrapper para resposta legada em HashMap
 *
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("QUESTÃO 2: ADAPTADOR PARA SISTEMA BANCÁRIO LEGADO");
        System.out.println("Padrão Implementado: ADAPTER PATTERN");
        System.out.println("=".repeat(70));

        // Create the legacy banking system (cannot be modified)
        LegacyBankingSystem legacySystem = new LegacyBankingSystem();

        // Create adapter to bridge modern interface with legacy system
        // Note: terminal_id is a mandatory legacy field not present in modern interface
        TransactionProcessor processor = new TransactionAdapter(legacySystem, "TERMINAL-BR-001");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 1: Transação Aprovada (BRL)");
        System.out.println("=".repeat(70));

        // Use modern, clean interface
        TransactionResponse response1 = processor.authorize("4111-1111-1111-1111", 5000.00, "BRL");
        System.out.println("\n[CLIENT] Received: " + response1);
        System.out.println("[CLIENT] Status: " + (response1.isApproved() ? "APPROVED ✓" : "DENIED ✗"));

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 2: Transação Negada - Limite Excedido (USD)");
        System.out.println("=".repeat(70));

        TransactionResponse response2 = processor.authorize("5500-0000-0000-0004", 15000.00, "USD");
        System.out.println("\n[CLIENT] Received: " + response2);
        System.out.println("[CLIENT] Status: " + (response2.isApproved() ? "APPROVED ✓" : "DENIED ✗"));

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 3: Transação Aprovada (EUR)");
        System.out.println("=".repeat(70));

        TransactionResponse response3 = processor.authorize("3782-822463-10005", 3500.00, "EUR");
        System.out.println("\n[CLIENT] Received: " + response3);
        System.out.println("[CLIENT] Status: " + (response3.isApproved() ? "APPROVED ✓" : "DENIED ✗"));

        System.out.println("\n" + "=".repeat(70));
        System.out.println("BENEFÍCIOS DO PADRÃO ADAPTER DEMONSTRADOS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Cliente usa interface moderna limpa (autorizar com parâmetros tipados)");
        System.out.println("✓ Sistema legado permanece inalterado (usa HashMap)");
        System.out.println("✓ Conversão automática de formatos de dados");
        System.out.println("✓ Tradução de códigos de moeda (BRL→3, USD→1, EUR→2)");
        System.out.println("✓ Conversão bidirecional (requisição e resposta)");
        System.out.println("✓ Campos obrigatórios do legado adicionados automaticamente");
        System.out.println("  (terminal_id e timestamp não existem na interface moderna)");
        System.out.println("=".repeat(70));
    }
}
