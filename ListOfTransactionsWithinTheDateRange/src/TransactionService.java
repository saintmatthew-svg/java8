import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionService {
    public List<Transaction> listOfTransactionInRange(List<Transaction> transactions, LocalDate startDate, LocalDate endDate) {
        return transactions.stream()
                .filter(transaction -> 
                    !transaction.getDate().isBefore(startDate) && 
                    !transaction.getDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
}