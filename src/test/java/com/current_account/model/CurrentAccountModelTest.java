package com.current_account.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.current_account.model.AccountModel;

public class CurrentAccountModelTest {

  @Test
  public void testInitialBalanceAndRate() {
    AccountModel account = new AccountModel(5000f, 12f);
    assertEquals(5000f, account.getBalance(), 0.001f);
    assertEquals(12f, account.annualRate, 0.001f);
    assertEquals(0, account.numberOfDeposits);
    assertEquals(0, account.numberOfWithdrawals);
    assertEquals(0f, account.monthlyCommission, 0.001f);
  }

  @Test
  public void testPrintReturnsCorrectValues() {
    // Prueba que print retorna los valores correctos
    AccountModel account = new AccountModel(10000f, 10f);
    String expected =
        "Saldo: $10000.0\n"
            + "Número de consignaciones: 0\n"
            + "Número de retiros: 0\n"
            + "Tasa anual: 10.0%\n"
            + "Comisión mensual: $0.0";
    assertEquals(expected, account.print());
  }
}
