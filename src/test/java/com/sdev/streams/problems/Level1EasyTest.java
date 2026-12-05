package com.sdev.streams.problems;

import com.sdev.streams.data.SampleData;
import com.sdev.streams.model.Transaction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.sdev.streams.problems.Amounts.bd;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Level 1: Easy")
class Level1EasyTest {

    private final List<Transaction> txns = SampleData.transactions();

    @Test
    @DisplayName("E1 successful transactions, original order")
    void successfulTransactions() {
        List<String> ids = Level1Easy.successfulTransactions(txns).stream().map(Transaction::id).toList();
        assertEquals(List.of("T01", "T02", "T04", "T05", "T06", "T07", "T09", "T11", "T12", "T13", "T15"), ids);
    }

    @Test
    @DisplayName("E2 distinct merchant categories, sorted")
    void distinctMerchantCategories() {
        assertEquals(List.of("DINING", "GROCERY", "SALARY", "SOFTWARE", "TRANSFER", "TRAVEL"),
                Level1Easy.distinctMerchantCategories(txns));
    }

    @Test
    @DisplayName("E3 count failed")
    void countFailed() {
        assertEquals(3, Level1Easy.countFailed(txns));
    }

    @Test
    @DisplayName("E4 ids above a threshold (strictly greater)")
    void idsAbove() {
        assertEquals(List.of("T02", "T07", "T12"), Level1Easy.idsAbove(txns, bd("10000")));
        assertEquals(List.of("T07"), Level1Easy.idsAbove(txns, bd("50000.00")));
    }

    @Test
    @DisplayName("E5 has pending")
    void hasPending() {
        assertTrue(Level1Easy.hasPending(txns, "A4"));
        assertFalse(Level1Easy.hasPending(txns, "A1"));
        assertFalse(Level1Easy.hasPending(List.of(), "A4"));
    }
}
