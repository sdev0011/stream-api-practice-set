package com.sdev.streams.problems;

import com.sdev.streams.data.SampleData;
import com.sdev.streams.model.Transaction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.SortedMap;

import static com.sdev.streams.problems.Amounts.assertAmount;
import static com.sdev.streams.problems.Amounts.assertAmounts;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Level 3: Hard")
class Level3HardTest {

    private final List<Transaction> txns = SampleData.transactions();

    @Test
    @DisplayName("H1 net balance per account, sorted by id")
    void netBalanceByAccount() {
        SortedMap<String, java.math.BigDecimal> result = Level3Hard.netBalanceByAccount(txns);
        assertEquals(List.of("A1", "A2", "A3", "A4", "A5"), List.copyOf(result.keySet()));
        assertAmounts(Map.of(
                "A1", "44300.00",
                "A2", "12699.50",
                "A3", "1800.00",
                "A4", "75000.00",
                "A5", "-105.90"), result);
    }

    @Test
    @DisplayName("H2 largest transaction per account")
    void largestPerAccount() {
        Map<String, Transaction> result = Level3Hard.largestPerAccount(txns);
        assertEquals(5, result.size());
        assertEquals("T02", result.get("A1").id());
        assertEquals("T12", result.get("A2").id());
        assertEquals("T13", result.get("A3").id());
        assertEquals("T07", result.get("A4").id());
        assertEquals("T10", result.get("A5").id());
    }

    @Test
    @DisplayName("H3 daily successful volume, sorted by date")
    void dailyVolume() {
        SortedMap<LocalDate, java.math.BigDecimal> result = Level3Hard.dailyVolume(txns);
        assertEquals(List.of(LocalDate.parse("2026-01-10"), LocalDate.parse("2026-01-11"), LocalDate.parse("2026-01-12")),
                List.copyOf(result.keySet()));
        assertAmount("53920.50", result.get(LocalDate.parse("2026-01-10")));
        assertAmount("75125.90", result.get(LocalDate.parse("2026-01-11")));
        assertAmount("21260.00", result.get(LocalDate.parse("2026-01-12")));
    }

    @Test
    @DisplayName("H4 second-highest distinct amount")
    void secondHighestAmount() {
        assertAmount("50000.00", Level3Hard.secondHighestAmount(txns).orElseThrow());
        // T03 and T04 share one amount, so there is no second distinct value.
        List<Transaction> sameAmount = txns.stream().filter(t -> t.id().equals("T03") || t.id().equals("T04")).toList();
        assertEquals(Optional.empty(), Level3Hard.secondHighestAmount(sameAmount));
    }

    @Test
    @DisplayName("H5 average successful debit per category")
    void averageDebitByCategory() {
        Map<String, Double> result = Level3Hard.averageDebitByCategory(txns);
        assertEquals(4, result.size());
        assertEquals(82.95, result.get("DINING"), 1e-9);
        assertEquals(1500.0, result.get("GROCERY"), 1e-9);
        assertEquals(70.0, result.get("SOFTWARE"), 1e-9);
        assertEquals(3250.25, result.get("TRAVEL"), 1e-9);
    }
}
