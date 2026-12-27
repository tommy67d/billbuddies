package com.example.billbuddies.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class MoneyTest {

    @Test
    public void parseAcceptsCommaAndDot() {
        assertEquals(Long.valueOf(1250), Money.parseToCents("12,50"));
        assertEquals(Long.valueOf(1250), Money.parseToCents("12.5"));
        assertEquals(Long.valueOf(700), Money.parseToCents(" 7 "));
    }

    @Test
    public void parseRejectsInvalidInput() {
        assertNull(Money.parseToCents(""));
        assertNull(Money.parseToCents("abc"));
        assertNull(Money.parseToCents("1,234"));
        assertNull(Money.parseToCents(null));
    }

    @Test
    public void formatUsesGermanStyle() {
        assertEquals("12,50 €", Money.format(1250));
        assertEquals("1.234,05 €", Money.format(123405));
        assertEquals("0,01 €", Money.format(1));
        assertEquals("1234,05", Money.formatPlain(123405));
    }

    @Test
    public void formatPlainCanBeParsedAgain() {
        assertEquals(Long.valueOf(123405), Money.parseToCents(Money.formatPlain(123405)));
    }
}
