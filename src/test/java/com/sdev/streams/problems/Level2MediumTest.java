package com.sdev.streams.problems;

import com.sdev.streams.data.SampleData;
import com.sdev.streams.model.Currency;
import com.sdev.streams.model.Transaction;
import com.sdev.streams.model.TxnStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static com.sdev.streams.problems.Amounts.assertAmounts;
import static com.sdev.streams.problems.Amounts.bd;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Level 2: Medium")
class Level2MediumTest {

    private final List<Transaction> txns = SampleData.transactions();

    @Test
    @DisplayName("M1 successful total per currency")
    void successfulTotalByCurrency() {
        assertAmounts(Map.of(
                        Currency.INR, "148000.50",
                        Currency.GBP, "2120.00",
                        Currency.USD, "140.00",
                        Currency.EUR, "45.90"),
                Level2Medium.successfulTotalByCurrency(txns));
    }

    @Test
    @DisplayName("M2 ids grouped by status")
    void idsByStatus() {
        assertEquals(Map.of(
                        TxnStatus.SUCCESS, List.of("T01", "T02", "T04", "T05", "T06", "T07", "T09", "T11", "T12", "T13", "T15"),
                        TxnStatus.FAILED, List.of("T03", "T10", "T14"),
                        TxnStatus.PENDING, List.of("T08")),
                Level2Medium.idsByStatus(txns));
    }

    @Test
    @DisplayName("M3 top N by amount, ties broken by id")
    void topNByAmount() {
        assertEquals(List.of("T07", "T02", "T12"), ids(Level2Medium.topNByAmount(txns, 3)));
        // T03 and T04 have the same amount, so id order decides.
        assertEquals(List.of("T07", "T02", "T12", "T11", "T03", "T04"), ids(Level2Medium.topNByAmount(txns, 6)));
    }

    @Test
    @DisplayName("M4 count large vs small")
    void countLargeVsSmall() {
        assertEquals(Map.of(true, 9L, false, 6L), Level2Medium.countLargeVsSmall(txns, bd("1000")));
    }

    @Test
    @DisplayName("M5 customers who spent in a category (successful only)")
    void customersWhoSpentIn() {
        assertEquals(List.of("Aarav Sharma", "Priya Nair"),
                Level2Medium.customersWhoSpentIn(txns, SampleData.accounts(), "TRAVEL"));
        assertEquals(List.of(), Level2Medium.customersWhoSpentIn(txns, SampleData.accounts(), "CRYPTO"));
    }

    private static List<String> ids(List<Transaction> list) {
        return list.stream().map(Transaction::id).toList();
    }
}
