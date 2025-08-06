import org.junit.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class TransactionsTest {
    @Test
    public void testTransactionReturnsTransactionOnTheDateRange() {
        List<Transaction> transactions = Arrays.asList(
            new Transaction("bolu", "john", 100.0, LocalDate.parse("2019-01-01")),
            new Transaction("john", "bolu", 1000.0, LocalDate.parse("2019-01-02")),
            new Transaction("mat", "sam", 10000.0, LocalDate.parse("2019-01-03")),
            new Transaction("gabriel", "tayo", 10000.0, LocalDate.parse("2019-01-04")),
            new Transaction("matthew", "samuel", 10000.0, LocalDate.parse("2019-01-05")),
            new Transaction("apostle", "james", 10000.0, LocalDate.parse("2019-01-06"))
        );

        List<Transaction> expectedResult = Arrays.asList(
            new Transaction("mat", "sam", 10000.0, LocalDate.parse("2019-01-03")),
            new Transaction("gabriel", "tayo", 10000.0, LocalDate.parse("2019-01-04")),
            new Transaction("matthew", "samuel", 10000.0, LocalDate.parse("2019-01-05")),
            new Transaction("apostle", "james", 10000.0, LocalDate.parse("2019-01-06"))
        );

        TransactionService transactionService = new TransactionService();
        List<Transaction> actualResult = transactionService.listOfTransactionInRange(
            transactions,
            LocalDate.parse("2019-01-03"),
            LocalDate.parse("2019-01-06")
        );

        assertEquals(expectedResult, actualResult);
        assertEquals(4, actualResult.size());
    }
}