package com.sdev.streams.problems;

import com.sdev.streams.model.Transaction;
import com.sdev.streams.model.TxnStatus;

import java.math.BigDecimal;
import java.util.List;

/**
 * Level 1: Easy.
 * <p>
 * Covers: filter, map, distinct, sorted, count, anyMatch, toList.
 * Tests: {@code Level1EasyTest}.
 */
public final class Level1Easy {

    private Level1Easy() {
    }

    /**
     * E1. Return only the transactions whose status is SUCCESS, in their original order.
     */
    public static List<Transaction> successfulTransactions(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * E2. Return every merchant category that appears at least once,
     * with no duplicates, sorted alphabetically.
     */
    public static List<String> distinctMerchantCategories(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * E3. Count how many transactions FAILED.
     */
    public static long countFailed(List<Transaction> txns) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * E4. Return the ids of transactions whose amount is strictly greater than
     * {@code threshold}, in their original order. (Ignore currency.)
     */
    public static List<String> idsAbove(List<Transaction> txns, BigDecimal threshold) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }

    /**
     * E5. Return true if the given account has at least one PENDING transaction.
     */
    public static boolean hasPending(List<Transaction> txns, String accountId) {
        // TODO: your solution here
        throw new UnsupportedOperationException("Not solved yet");
    }
}
