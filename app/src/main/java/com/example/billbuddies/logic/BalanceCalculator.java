package com.example.billbuddies.logic;

import com.example.billbuddies.model.Expense;
import com.example.billbuddies.model.Payment;
import com.example.billbuddies.model.Transfer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BalanceCalculator {
    private BalanceCalculator() {
    }

    public static Map<String, Long> netBalances(List<Expense> expenses, List<Payment> payments) {
        Map<String, Long> net = new HashMap<>();
        for (Expense expense : expenses) {
            net.merge(expense.paidByUid, expense.amountCents, Long::sum);
            for (Map.Entry<String, Long> share : expense.shares.entrySet()) {
                net.merge(share.getKey(), -share.getValue(), Long::sum);
            }
        }
        for (Payment payment : payments) {
            net.merge(payment.fromUid, payment.amountCents, Long::sum);
            net.merge(payment.toUid, -payment.amountCents, Long::sum);
        }
        return net;
    }


    public static List<Transfer> simplify(Map<String, Long> net) {
        Map<String, Long> rest = new TreeMap<>(net);
        List<Transfer> transfers = new ArrayList<>();
        String debtor = largest(rest, -1);
        String creditor = largest(rest, 1);
        while (debtor != null && creditor != null) {
            long amount = Math.min(-rest.get(debtor), rest.get(creditor));
            transfers.add(new Transfer(debtor, creditor, amount));
            rest.put(debtor, rest.get(debtor) + amount);
            rest.put(creditor, rest.get(creditor) - amount);
            debtor = largest(rest, -1);
            creditor = largest(rest, 1);
        }
        return transfers;
    }

    private static String largest(Map<String, Long> rest, int sign) {
        String best = null;
        long bestValue = 0;
        for (Map.Entry<String, Long> entry : rest.entrySet()) {
            if (entry.getValue() * sign > bestValue) {
                best = entry.getKey();
                bestValue = entry.getValue() * sign;
            }
        }
        return best;
    }
}