package prova.ex2;

import java.util.HashMap;
import java.util.UUID;

public class LegacyBankingSystem {
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("\n[LEGACY SYSTEM] Processing transaction with parameters:");
        System.out.println("  " + parametros);

        HashMap<String, Object> response = new HashMap<>();

        if (!parametros.containsKey("terminal_id")) {
            response.put("status_code", 400);
            response.put("mensagem", "ERRO: Campo obrigatorio 'terminal_id' ausente");
            return response;
        }

        if (!parametros.containsKey("timestamp")) {
            response.put("status_code", 400);
            response.put("mensagem", "ERRO: Campo obrigatorio 'timestamp' ausente");
            return response;
        }

        String numeroCartao = (String) parametros.get("numero_cartao");
        Double valor = (Double) parametros.get("valor");
        Integer codigoMoeda = (Integer) parametros.get("codigo_moeda");

        if (numeroCartao == null || valor == null || codigoMoeda == null) {
            response.put("status_code", 400);
            response.put("mensagem", "ERRO: Parametros invalidos");
            return response;
        }

        boolean approved = valor < 10000.0;

        response.put("status_code", approved ? 200 : 403);
        response.put("transaction_id", UUID.randomUUID().toString());
        response.put("mensagem", approved ? "Transacao aprovada" : "Transacao negada - limite excedido");
        response.put("valor", valor);
        response.put("codigo_moeda", codigoMoeda);

        System.out.println("[LEGACY SYSTEM] Response: " + response);

        return response;
    }

    public String getCurrencyName(int code) {
        switch (code) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "UNKNOWN";
        }
    }
}
