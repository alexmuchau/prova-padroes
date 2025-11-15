package prova.ex2;

public interface TransactionProcessor {
    TransactionResponse authorize(String cardNumber, double amount, String currency);
}
