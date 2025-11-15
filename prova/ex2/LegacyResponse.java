package prova.ex2;

import java.util.HashMap;

/**
 * Wrapper for legacy system response format.
 *
 * The legacy system returns data as a HashMap with string keys.
 * This class provides helper methods to access the data.
 *
 * Design Pattern: Adapter Pattern (Adaptee Response)
 */
public class LegacyResponse {
    private final HashMap<String, Object> data;

    public LegacyResponse(HashMap<String, Object> data) {
        this.data = data;
    }

    public HashMap<String, Object> getData() {
        return data;
    }

    public Object get(String key) {
        return data.get(key);
    }

    public int getStatusCode() {
        return (int) data.getOrDefault("status_code", 0);
    }

    public String getTransactionId() {
        return (String) data.getOrDefault("transaction_id", "");
    }

    public String getMessage() {
        return (String) data.getOrDefault("mensagem", "");
    }

    public int getCurrencyCode() {
        return (int) data.getOrDefault("codigo_moeda", 0);
    }

    public double getAmount() {
        return (double) data.getOrDefault("valor", 0.0);
    }

    @Override
    public String toString() {
        return "LegacyResponse" + data.toString();
    }
}
