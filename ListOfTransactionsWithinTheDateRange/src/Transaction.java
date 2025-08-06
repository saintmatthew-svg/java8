import java.time.LocalDate;
import java.util.Objects;

public class Transaction {
    private String sender;
    private String receiver;
    private double amount;
    private LocalDate date;

    public Transaction(String sender, String receiver, double amount, LocalDate date) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("Transaction(sender = %s, receiver = %s, amount = %.2f, date = %s)",
                sender, receiver, amount, date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sender, receiver, amount, date);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Transaction that = (Transaction) object;
        return Double.compare(that.amount, amount) == 0 &&
                Objects.equals(sender, that.sender) &&
                Objects.equals(receiver, that.receiver) &&
                Objects.equals(date, that.date);
    }



}