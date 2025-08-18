package com.current_account.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SavingsAccountModelTest {
    @Test
    public void testInitialActiveStatus() {
    SavingsAccountModel account = new SavingsAccountModel(5000f, 12f);
    assertFalse(account.isActive(), "La cuenta debe estar inactiva con saldo < 10000");
    account = new SavingsAccountModel(10000f, 12f);
    assertTrue(account.isActive(), "La cuenta debe estar activa con saldo >= 10000");
    }

    @Test
    public void testDepositWhenInactiveThrowsException() {
    SavingsAccountModel account = new SavingsAccountModel(5000f, 12f);
    assertThrows(IllegalStateException.class, () -> account.deposit(1000f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfDeposits, "No debe incrementar consignaciones");
    }

    @Test
    public void testDepositWhenActive() {
    SavingsAccountModel account = new SavingsAccountModel(10000f, 12f);
    account.deposit(1000f);
    assertEquals(11000f, account.getBalance(), 0.001f, "El saldo debe aumentar en 1000");
    assertEquals(1, account.numberOfDeposits, "El número de consignaciones debe ser 1");
    assertTrue(account.isActive(), "La cuenta debe permanecer activa");
    }

    @Test
    public void testWithdrawWhenInactiveThrowsException() {
    SavingsAccountModel account = new SavingsAccountModel(5000f, 12f);
    assertThrows(IllegalStateException.class, () -> account.withdraw(500f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfWithdrawals, "No debe incrementar retiros");
    }

    @Test
    public void testWithdrawWhenActive() {
    SavingsAccountModel account = new SavingsAccountModel(10000f, 12f);
    account.withdraw(500f);
    assertEquals(9500f, account.getBalance(), 0.001f, "El saldo debe disminuir en 500");
    assertEquals(1, account.numberOfWithdrawals, "El número de retiros debe ser 1");
    assertFalse(account.isActive(), "La cuenta debe estar inactiva tras retiro");
    }

    @Test
    public void testMonthlyStatementWithExcessWithdrawals() {
    SavingsAccountModel account = new SavingsAccountModel(10000f, 12f);
    account.deposit(1000f); // Saldo = $11000
    for (int i = 0; i < 6; i++) {
      account.withdraw(1000f); // 6 retiros
    }
    account.monthlyStatement();
    float expectedBalance = (11000f - 6000f - 2000f) * (1 + (12f / 12 / 100)); // (11000 - 6000 - 2000) * 1.01 = 3030
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe incluir interés y comisión por 2 retiros extras");
    assertEquals(2000f, account.monthlyCommission, 0.001f, "La comisión debe ser $2000 por 2 retiros extras");
    }

    @Test
    public void testPrintReturnsCorrectValues() {
    SavingsAccountModel account = new SavingsAccountModel(10000f, 12f);
    account.deposit(1000f);
    account.withdraw(500f);
    String expected = "Saldo: $10500.0\n" +
                        "Comisión mensual: $0.0\n" +
                        "Número de transacciones: 2";
    assertEquals(expected, account.print(), "El método print debe retornar los valores correctos");
    }
}
