import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TransactionService transactionService = new TransactionService();

        List<Transaction> transactions = Arrays.asList(
                new Transaction("bolu", "john", 100.0, LocalDate.parse("2019-01-01")),
                new Transaction("john", "bolu", 1000.0, LocalDate.parse("2019-01-02")),
                new Transaction("mat", "sam", 10000.0, LocalDate.parse("2019-01-03")),
                new Transaction("gabriel", "tayo", 10000.0, LocalDate.parse("2019-01-04")),
                new Transaction("matthew", "samuel", 10000.0, LocalDate.parse("2019-01-05")),
                new Transaction("apostle", "james", 10000.0, LocalDate.parse("2019-01-06"))
        );

        List<Transaction> result = transactionService.listOfTransactionInRange(
            transactions,
            LocalDate.parse("2019-01-03"), 
            LocalDate.parse("2019-01-05")
        );
        
        System.out.println(result);
    }
}