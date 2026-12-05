package com.sdev.streams.problems;

import com.sdev.streams.model.Account;
import com.sdev.streams.model.Currency;
import com.sdev.streams.model.Transaction;
import com.sdev.streams.model.TxnStatus;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Level 2: Medium.
 * <p>
 * Covers: groupingBy with downstream collectors, reducing, partitioningBy,
 * multi-key Comparators, limit, joining two collections.
 * Tests: {@code Level2MediumTest}.
 */
public final class Level2Medium {

    private Level2Medium() {
    }

    /**
     * M1. Total amount of SUCCESSFUL transactions per currency.
     * Use BigDecimal arithmetic, not double.
     */
    public static Map<Currency, BigDecimal> successfulTotalByCurrency(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * M2. Group transaction ids by status. Within each status keep the original order.
     */
    public static Map<TxnStatus, List<String>> idsByStatus(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * M3. Return the {@code n} largest transactions by amount (descending).
     * Break ties by id ascending. (Ignore currency.)
     */
    public static List<Transaction> topNByAmount(List<Transaction> txns, int n) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * M4. Split transactions into "large" (amount strictly greater than {@code threshold})
     * and "small", and count each side. Key true = large, false = small.
     */
    public static Map<Boolean, Long> countLargeVsSmall(List<Transaction> txns, BigDecimal threshold) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * M5. Names of customers who made at least one SUCCESSFUL transaction in the given
     * merchant category. No duplicates, sorted alphabetically.
     * Hint: build an id -> Account lookup map first.
     */
    public static List<String> customersWhoSpentIn(List<Transaction> txns, List<Account> accounts, String category) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }
}
