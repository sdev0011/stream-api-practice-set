package com.sdev.streams.problems;

import com.sdev.streams.data.SampleData;
import com.sdev.streams.model.Currency;
import com.sdev.streams.model.Transaction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

import static com.sdev.streams.problems.Amounts.assertAmount;
import static com.sdev.streams.problems.Amounts.assertAmounts;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Level 4: Expert")
class Level4ExpertTest {

    private final List<Transaction> txns = SampleData.transactions();

    @Test
    @DisplayName("X1 min and max with teeing")
    void minAndMax() {
        Level4Expert.MinMax result = Level4Expert.minAndMax(txns);
        assertAmount("45.90", result.min());
        assertAmount("75000.00", result.max());
    }

    @Test
    @DisplayName("X2 custom collector, sequential and parallel")
    void toAmountStats() {
        List<Transaction> inrSuccess = txns.stream()
                .filter(Transaction::isSuccessful)
                .filter(t -> t.currency() == Currency.INR)
                .toList();

        Level4Expert.AmountStats sequential = inrSuccess.stream().collect(Level4Expert.toAmountStats());
        assertEquals(6, sequential.count());
        assertAmount("148000.50", sequential.total());

        // 1,000 copies of the full dataset, so the parallel stream really splits and the combiner runs.
        List<Transaction> big = IntStream.range(0, 1_000).boxed().flatMap(i -> txns.stream()).toList();
        Level4Expert.AmountStats parallel = big.parallelStream().collect(Level4Expert.toAmountStats());
        assertEquals(15_000, parallel.count());
        assertAmount("155405.90", parallel.total().divide(java.math.BigDecimal.valueOf(1_000)));
    }

    @Test
    @DisplayName("X3 sliding window sums")
    void slidingWindowSums() {
        assertAmounts(List.of(
                        "53800.50", "52420.50", "2500.50", "75200.00", "75125.90",
                        "77045.90", "17045.90", "21200.00", "19260.00"),
                Level4Expert.slidingWindowSums(txns, 3));
        assertEquals(Collections.emptyList(), Level4Expert.slidingWindowSums(txns, 50));
    }

    @Test
    @DisplayName("X4 failure rate per account, ordered")
    void failureRateByAccount() {
        Map<String, Double> result = Level4Expert.failureRateByAccount(txns);
        assertEquals(List.of("A2", "A4", "A5", "A1", "A3"), List.copyOf(result.keySet()));
        assertEquals(1.0 / 3, result.get("A2"), 1e-9);
        assertEquals(0.0, result.get("A1"), 1e-9);
    }

    @Test
    @DisplayName("X5 accounts debiting in multiple currencies")
    void accountsWithMultiCurrencyDebits() {
        assertEquals(Set.of("A3", "A5"), Level4Expert.accountsWithMultiCurrencyDebits(txns));
        assertEquals(List.of("A3", "A5"), List.copyOf(Level4Expert.accountsWithMultiCurrencyDebits(txns)));
    }
}
