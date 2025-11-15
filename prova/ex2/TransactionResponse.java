package prova.ex2;

public class TransactionResponse {
    private final boolean approved;
    private final String transactionId;
    private final String message;
    private final double amount;
    private final String currency;

    public TransactionResponse(boolean approved, String transactionId,
                              String message, double amount, String currency) {
        this.approved = approved;
        this.transactionId = transactionId;
        this.message = message;
        this.amount = amount;
        this.currency = currency;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getMessage() {
        return message;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return String.format("TransactionResponse[approved=%s, id=%s, amount=%.2f %s, message=%s]",
                           approved, transactionId, amount, currency, message);
    }
}
