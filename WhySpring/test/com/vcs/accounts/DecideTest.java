package com.vcs.accounts;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class DecideTest {
    @Test
    public void checksOverdraftBeforeCurrentWithdrawal() {
        StringBuilder calls = new StringBuilder();
        new Decide().invokeMyAccount(new CurrentAccount() {
            @Override public void overDraft() { calls.append("check "); }
            @Override public void withdraw() { calls.append("withdraw"); }
        });
        assertEquals("check withdraw", calls.toString());
    }

    @Test
    public void withdrawsOnceFromSavings() {
        StringBuilder calls = new StringBuilder();
        new Decide().invokeMyAccount(new SavingsAccount() {
            @Override public void withdraw() { calls.append("withdraw"); }
        });
        assertEquals("withdraw", calls.toString());
    }
}
