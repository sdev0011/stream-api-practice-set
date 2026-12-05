package com.sdev.streams.data;

import com.sdev.streams.model.Account;
import com.sdev.streams.model.Currency;
import com.sdev.streams.model.Transaction;
import com.sdev.streams.model.TxnStatus;
import com.sdev.streams.model.TxnType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.sdev.streams.model.Currency.*;
import static com.sdev.streams.model.TxnStatus.*;
import static com.sdev.streams.model.TxnType.*;

/**
 * Small, fixed dataset shared by every problem and test.
 * Kept deliberately small so expected answers can be checked by hand.
 */
public final class SampleData {

    private SampleData() {
    }

    public static List<Account> accounts() {
        return List.of(
                new Account("A1", "Aarav Sharma", "Noida", INR),
                new Account("A2", "Priya Nair", "Pune", INR),
                new Account("A3", "John Miller", "London", GBP),
                new Account("A4", "Meera Iyer", "Gurugram", INR),
                new Account("A5", "Lukas Weber", "Berlin", EUR));
    }

    public static List<Transaction> transactions() {
        return List.of(
                txn("T01", "A1", "1500.00", INR, DEBIT, SUCCESS, "2026-01-10T09:05", "GROCERY"),
                txn("T02", "A1", "50000.00", INR, CREDIT, SUCCESS, "2026-01-10T10:00", "SALARY"),
                txn("T03", "A2", "2300.50", INR, DEBIT, FAILED, "2026-01-10T11:15", "TRAVEL"),
                txn("T04", "A2", "2300.50", INR, DEBIT, SUCCESS, "2026-01-10T11:20", "TRAVEL"),
                txn("T05", "A3", "120.00", GBP, DEBIT, SUCCESS, "2026-01-10T12:00", "DINING"),
                txn("T06", "A3", "80.00", USD, DEBIT, SUCCESS, "2026-01-11T08:30", "SOFTWARE"),
                txn("T07", "A4", "75000.00", INR, CREDIT, SUCCESS, "2026-01-11T09:00", "SALARY"),
                txn("T08", "A4", "999.00", INR, DEBIT, PENDING, "2026-01-11T09:45", "SOFTWARE"),
                txn("T09", "A5", "45.90", EUR, DEBIT, SUCCESS, "2026-01-11T13:10", "DINING"),
                txn("T10", "A5", "300.00", EUR, DEBIT, FAILED, "2026-01-11T13:12", "TRAVEL"),
                txn("T11", "A1", "4200.00", INR, DEBIT, SUCCESS, "2026-01-12T18:00", "TRAVEL"),
                txn("T12", "A2", "15000.00", INR, CREDIT, SUCCESS, "2026-01-12T10:00", "TRANSFER"),
                txn("T13", "A3", "2000.00", GBP, CREDIT, SUCCESS, "2026-01-12T09:00", "SALARY"),
                txn("T14", "A4", "1500.00", INR, DEBIT, FAILED, "2026-01-12T20:30", "GROCERY"),
                txn("T15", "A5", "60.00", USD, DEBIT, SUCCESS, "2026-01-12T21:00", "SOFTWARE"));
    }

    private static Transaction txn(String id, String accountId, String amount, Currency currency,
                                   TxnType type, TxnStatus status, String timestamp, String category) {
        return new Transaction(id, accountId, new BigDecimal(amount), currency, type, status,
                LocalDateTime.parse(timestamp), category);
    }
}
