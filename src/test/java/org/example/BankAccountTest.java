package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BankAccount Unit Tests")
class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        // Runs before EVERY @Test so each test starts with a fresh 1000.0 balance
        account = new BankAccount(1000.0);
    }

    @Test
    @DisplayName("Test 1: Valid deposit increases balance")
    void testDeposit() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance(), 0.001,
                "FAILED: Balance should be 1500.0 after depositing 500.0");
    }

    @Test
    @DisplayName("Test 2: Negative deposit throws IllegalArgumentException")
    void testNegativeDepositThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100.0),
                "FAILED: Depositing a negative amount should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Test 3: Valid withdrawal decreases balance")
    void testWithdraw() {
        account.withdraw(400.0);
        assertEquals(600.0, account.getBalance(), 0.001,
                "FAILED: Balance should be 600.0 after withdrawing 400.0");
    }

    @Test
    @DisplayName("Test 4: Overdrawing throws IllegalStateException")
    void testOverdrawThrowsException() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(2000.0),
                "FAILED: Withdrawing more than balance should throw IllegalStateException");
    }
}
