package com.sdev.streams.problems;

import com.sdev.streams.model.Transaction;
import com.sdev.streams.model.TxnType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

/**
 * Level 3: Hard.
 * <p>
 * Covers: toMap with merge functions, map factories (TreeMap), grouping by derived keys,
 * Optional-returning pipelines, averaging collectors.
 * Tests: {@code Level3HardTest}.
 */
public final class Level3Hard {

    private Level3Hard() {
    }

    /**
     * H1. Net balance per account from SUCCESSFUL transactions: CREDITs add, DEBITs subtract.
     * Ignore currency. Return a map sorted by account id.
     */
    public static SortedMap<String, BigDecimal> netBalanceByAccount(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * H2. For each account, the single largest transaction by amount (any status).
     * Solve it with {@code Collectors.toMap} and a merge function. Do not use groupingBy.
     */
    public static Map<String, Transaction> largestPerAccount(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * H3. Total SUCCESSFUL amount per calendar day, sorted by date. Ignore currency.
     */
    public static SortedMap<LocalDate, BigDecimal> dailyVolume(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * H4. The second-highest DISTINCT amount. Return empty if there is no such value
     * (for example, every transaction has the same amount).
     */
    public static Optional<BigDecimal> secondHighestAmount(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * H5. Average amount of SUCCESSFUL DEBIT transactions per merchant category.
     */
    public static Map<String, Double> averageDebitByCategory(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }
}
