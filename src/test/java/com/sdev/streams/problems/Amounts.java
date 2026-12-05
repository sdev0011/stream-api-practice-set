package com.sdev.streams.problems;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Test helpers: compare BigDecimals by value (so 2120.0 equals 2120.00). */
final class Amounts {

    private Amounts() {
    }

    static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }

    static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, bd(expected).compareTo(actual),
                () -> "expected " + expected + " but was " + actual);
    }

    static <K> void assertAmounts(Map<K, String> expected, Map<K, BigDecimal> actual) {
        assertEquals(expected.keySet(), actual.keySet(), "keys differ");
        expected.forEach((key, value) -> assertAmount(value, actual.get(key)));
    }

    static void assertAmounts(List<String> expected, List<BigDecimal> actual) {
        assertEquals(expected.size(), actual.size(), "size differs");
        for (int i = 0; i < expected.size(); i++) {
            assertAmount(expected.get(i), actual.get(i));
        }
    }
}
