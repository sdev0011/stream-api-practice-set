package com.sdev.streams.model;

/**
 * A customer account.
 *
 * @param id           unique account id, e.g. "A1"
 * @param customerName account holder's name
 * @param city         home city of the account holder
 * @param baseCurrency the account's home currency
 */
public record Account(String id, String customerName, String city, Currency baseCurrency) {
}
