package com.sdev.streams.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * A single payment transaction on an account.
 *
 * @param id               unique transaction id, e.g. "T01"
 * @param accountId        id of the {@link Account} the transaction belongs to
 * @param amount           positive amount, always with scale 2
 * @param currency         currency the amount is expressed in
 * @param type             CREDIT (money in) or DEBIT (money out)
 * @param status           processing outcome
 * @param timestamp        when the transaction was initiated
 * @param merchantCategory e.g. GROCERY, TRAVEL, SALARY
 */
public record Transaction(
        String id,
        String accountId,
        BigDecimal amount,
        Currency currency,
        TxnType type,
        TxnStatus status,
        LocalDateTime timestamp,
        String merchantCategory) {

    public boolean isSuccessful() {
        return status == TxnStatus.SUCCESS;
    }
}
