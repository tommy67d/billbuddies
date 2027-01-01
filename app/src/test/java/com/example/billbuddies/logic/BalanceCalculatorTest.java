package com.example.billbuddies.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.billbuddies.model.Expense;
import com.example.billbuddies.model.Payment;
import com.example.billbuddies.model.Transfer;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BalanceCalculatorTest {

    private static Expense expense(String payer, long amount, String... uids) {
        Expense expense = new Expense();
        expense.paidByUid = payer;
        expense.amountCents = amount;
        for (int i = 0; i < uids.length; i++) {
            expense.shares.put(uids[i], amount / uids.length + (i < amount % uids.length ? 1 : 0));
        }
        return expense;
    }

    private static long sum(Map<String, Long> map) {
        long sum = 0;
        for (long value : map.values()) {
            sum += value;
        }
        return sum;
    }

    @Test
    public void netBalancesSumIsZero() {
        List<Expense> expenses = Arrays.asList(
                expense("a", 1000, "a", "b", "c"),
                expense("b", 2999, "a", "b", "c"),
                expense("c", 1, "a", "c"));
        List<Payment> payments = Collections.singletonList(new Payment("a", "b", 500));
        Map<String, Long> net = BalanceCalculator.netBalances(expenses, payments);
        assertEquals(0, sum(net));
    }

    @Test
    public void netBalanceFormula() {
        // a zahlt 30,00 € für a, b, c -> a bekommt 20,00 €, b und c schulden je 10,00 €
        Map<String, Long> net = BalanceCalculator.netBalances(
                Collections.singletonList(expense("a", 3000, "a", "b", "c")), new ArrayList<>());
        assertEquals(Long.valueOf(2000), net.get("a"));
        assertEquals(Long.valueOf(-1000), net.get("b"));
        assertEquals(Long.valueOf(-1000), net.get("c"));
    }

    @Test
    public void simplifyChainAtoBtoCBecomesAtoC() {
        // a schuldet b 10 €, b schuldet c 10 € -> nur noch a zahlt c 10 €
        List<Expense> expenses = Arrays.asList(expense("b", 1000, "a"), expense("c", 1000, "b"));
        List<Transfer> transfers = BalanceCalculator.simplify(BalanceCalculator.netBalances(expenses, new ArrayList<>()));
        assertEquals(1, transfers.size());
        assertEquals("a", transfers.get(0).fromUid);
        assertEquals("c", transfers.get(0).toUid);
        assertEquals(1000, transfers.get(0).amountCents);
    }

    @Test
    public void simplifyMatchesLargestDebtorWithLargestCreditor() {
        Map<String, Long> net = new HashMap<>();
        net.put("a", -700L);
        net.put("b", -300L);
        net.put("c", 600L);
        net.put("d", 400L);
        List<Transfer> transfers = BalanceCalculator.simplify(net);
        assertEquals(3, transfers.size());
        assertTransfer(transfers.get(0), "a", "c", 600);
        assertTransfer(transfers.get(1), "b", "d", 300);
        assertTransfer(transfers.get(2), "a", "d", 100);
    }

    @Test
    public void paymentSettlesBalance() {
        List<Expense> expenses = Collections.singletonList(expense("a", 2000, "a", "b"));
        List<Payment> payments = Collections.singletonList(new Payment("b", "a", 1000));
        Map<String, Long> net = BalanceCalculator.netBalances(expenses, payments);
        assertEquals(Long.valueOf(0), net.get("a"));
        assertEquals(Long.valueOf(0), net.get("b"));
        assertTrue(BalanceCalculator.simplify(net).isEmpty());
    }

    private static void assertTransfer(Transfer transfer, String from, String to, long amount) {
        assertEquals(from, transfer.fromUid);
        assertEquals(to, transfer.toUid);
        assertEquals(amount, transfer.amountCents);
    }
}
