package prova.ex2;

import java.util.HashMap;

/**
 * Adapter that bridges modern TransactionProcessor interface with legacy system.
 *
 * Design Pattern: ADAPTER PATTERN
 *
 * Justification:
 * - Allows incompatible interfaces to work together
 * - Translates modern clean API to legacy HashMap-based API
 * - Handles bidirectional conversion (request and response)
 * - Adds mandatory legacy fields that don't exist in modern interface
 *
 * SOLID Principles:
 * - Single Responsibility: Only responsible for adapting between interfaces
 * - Open/Closed: Can extend without modifying legacy or modern code
 * - Dependency Inversion: Depends on TransactionProcessor abstraction
 *
 * This adapter:
 * 1. Converts modern method calls to legacy HashMap format
 * 2. Translates currency codes (USD=1, EUR=2, BRL=3)
 * 3. Adds mandatory legacy fields (terminal_id, timestamp)
 * 4. Converts legacy HashMap responses to modern TransactionResponse
 */
public class TransactionAdapter implements TransactionProcessor {
    private final LegacyBankingSystem legacySystem;
    private final String terminalId;

    /**
     * Creates an adapter with a terminal ID.
     * The terminal ID is a mandatory legacy field that doesn't exist in modern interface.
     *
     * @param legacySystem The legacy banking system to adapt
     * @param terminalId Terminal identifier required by legacy system
     */
    public TransactionAdapter(LegacyBankingSystem legacySystem, String terminalId) {
        this.legacySystem = legacySystem;
        this.terminalId = terminalId;
    }

    @Override
    public TransactionResponse authorize(String cardNumber, double amount, String currency) {
        System.out.println("\n[ADAPTER] Converting modern request to legacy format...");

        // Step 1: Convert modern parameters to legacy HashMap format
        HashMap<String, Object> legacyParams = convertToLegacyFormat(cardNumber, amount, currency);

        // Step 2: Call legacy system
        HashMap<String, Object> legacyResponse = legacySystem.processarTransacao(legacyParams);

        // Step 3: Convert legacy response to modern format (bidirectional conversion)
        TransactionResponse modernResponse = convertToModernFormat(legacyResponse, currency);

        System.out.println("[ADAPTER] Converted to modern response: " + modernResponse);

        return modernResponse;
    }

    /**
     * Converts modern parameters to legacy HashMap format.
     * This demonstrates the adapter's translation capability.
     *
     * Handles:
     * - Parameter name translation (cardNumber → numero_cartao)
     * - Currency code conversion (USD → 1, EUR → 2, BRL → 3)
     * - Adding mandatory legacy fields (terminal_id, timestamp)
     */
    private HashMap<String, Object> convertToLegacyFormat(String cardNumber, double amount, String currency) {
        HashMap<String, Object> params = new HashMap<>();

        // Convert parameter names to legacy format
        params.put("numero_cartao", cardNumber);
        params.put("valor", amount);

        // Convert currency string to legacy numeric code
        params.put("codigo_moeda", convertCurrencyToCode(currency));

        // Add mandatory legacy fields that don't exist in modern interface
        params.put("terminal_id", terminalId);
        params.put("timestamp", System.currentTimeMillis());

        return params;
    }

    /**
     * Converts legacy HashMap response to modern TransactionResponse.
     * This demonstrates bidirectional conversion capability.
     *
     * Handles:
     * - Status code interpretation (200 = approved, others = denied)
     * - Field name translation (mensagem → message)
     * - Currency code back to string (1 → USD, 2 → EUR, 3 → BRL)
     */
    private TransactionResponse convertToModernFormat(HashMap<String, Object> legacyResponse, String currency) {
        int statusCode = (int) legacyResponse.getOrDefault("status_code", 0);
        boolean approved = (statusCode == 200);

        String transactionId = (String) legacyResponse.getOrDefault("transaction_id", "");
        String message = (String) legacyResponse.getOrDefault("mensagem", "");
        double amount = (double) legacyResponse.getOrDefault("valor", 0.0);

        return new TransactionResponse(approved, transactionId, message, amount, currency);
    }

    /**
     * Converts currency string to legacy numeric code.
     * Requirement: USD=1, EUR=2, BRL=3
     */
    private int convertCurrencyToCode(String currency) {
        switch (currency.toUpperCase()) {
            case "USD":
                return 1;
            case "EUR":
                return 2;
            case "BRL":
                return 3;
            default:
                throw new IllegalArgumentException("Unsupported currency: " + currency);
        }
    }

    /**
     * Converts legacy currency code back to string.
     * Used for bidirectional conversion.
     */
    private String convertCodeToCurrency(int code) {
        switch (code) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "UNKNOWN";
        }
    }
}
