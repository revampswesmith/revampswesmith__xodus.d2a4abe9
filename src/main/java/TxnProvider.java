public class TxnProvider {

    private Transaction transaction;

    public TxnProvider(Transaction t) {
        this.transaction = t;
    }

    public Transaction getTransaction() {
        return transaction;
    }
}