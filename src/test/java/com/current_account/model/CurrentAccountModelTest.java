package com.current_account.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

//import com.current_account.model.AccountModel;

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

  /*@Test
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
  } */

  @Test
  public void testConstructorWithNegativeValuesThrowsException() {
    // Verifica que el constructor lance excepciones para valores negativos
    assertThrows(IllegalArgumentException.class, () -> new AccountModel(-100f, 12f));
    assertThrows(IllegalArgumentException.class, () -> new AccountModel(100f, -12f));
  }

  @Test
  public void testDepositIncreasesBalanceAndDeposits() {
    // Verifica que el depósito aumente el saldo y el contador
    AccountModel account = new AccountModel(5000f, 12f);
    account.deposit(1000f);
    assertEquals(6000f, account.getBalance(), 0.001f, "El saldo debe aumentar en 1000");
    assertEquals(1, account.numberOfDeposits, "El número de consignaciones debe ser 1");
  }

  @Test
  public void testDepositWithNegativeAmountThrowsException() {
    // Verifica que un depósito negativo lance excepción
    AccountModel account = new AccountModel(5000f, 12f);
    assertThrows(IllegalArgumentException.class, () -> account.deposit(-100f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfDeposits, "No debe incrementar consignaciones");
  }

  @Test
  public void testDepositWithZeroAmountThrowsException() {
    // Verifica que un depósito de cero lance excepción
    AccountModel account = new AccountModel(5000f, 12f);
    assertThrows(IllegalArgumentException.class, () -> account.deposit(0f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfDeposits, "No debe incrementar consignaciones");
  }

  @Test
  public void testWithdrawDecreasesBalanceAndIncreasesWithdrawals() {
    // Verifica que el retiro disminuya el saldo y aumente el contador
    AccountModel account = new AccountModel(5000f, 12f);
    account.withdraw(1000f);
    assertEquals(4000f, account.getBalance(), 0.001f, "El saldo debe disminuir en 1000");
    assertEquals(1, account.numberOfWithdrawals, "El número de retiros debe ser 1");
  }

  @Test
  public void testWithdrawWithNegativeAmountThrowsException() {
    // Verifica que un retiro negativo lance excepción
    AccountModel account = new AccountModel(5000f, 12f);
    assertThrows(IllegalArgumentException.class, () -> account.withdraw(-100f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfWithdrawals, "No debe incrementar retiros");
  }

  @Test
  public void testWithdrawExceedingBalanceThrowsException() {
    // Verifica que un retiro mayor al saldo lance excepción
    AccountModel account = new AccountModel(5000f, 12f);
    assertThrows(IllegalArgumentException.class, () -> account.withdraw(6000f));
    assertEquals(5000f, account.getBalance(), 0.001f, "El saldo no debe cambiar");
    assertEquals(0, account.numberOfWithdrawals, "No debe incrementar retiros");
  }

  @Test
  public void testCalculateMonthlyInterest() {
    // Verifica que el interés mensual se calcule correctamente
    AccountModel account = new AccountModel(5500f, 12f);
    account.calculateMonthlyInterest();
    float expectedBalance = 5500f * (1 + (12f / 12 / 100)); // 5500 * 1.01 = 5515
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe incluir el interés mensual");
  }

  @Test
  public void testMonthlyStatementWithZeroCommission() {
    // Verifica que el extracto mensual funcione sin comisión
    AccountModel account = new AccountModel(5500f, 12f);
    account.monthlyStatement();
    float expectedBalance = 5500f * (1 + (12f / 12 / 100)); // 5515
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe incluir el interés mensual");
  }

  @Test
  public void testMonthlyStatementWithCommission() {
    // Verifica que el extracto mensual reste la comisión correctamente
    AccountModel account = new AccountModel(5500f, 12f);
    account.monthlyCommission = 100f;
    account.monthlyStatement();
    float expectedBalance = (5500f - 100f) * (1 + (12f / 12 / 100)); // 5400 * 1.01 = 5454
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe restar comisión y sumar interés");
  }

  @Test
  public void testPrintReturnsCorrectValues() {
    // Verifica que print retorna los valores correctos
    AccountModel account = new AccountModel(10000f, 10f);
    String expected = "Saldo: $10000.0\n" +
                      "Número de consignaciones: 0\n" +
                      "Número de retiros: 0\n" +
                      "Tasa anual: 10.0%\n" +
                      "Comisión mensual: $0.0";
    assertEquals(expected, account.print(), "El método print debe retornar los valores correctos");
  }

  @Test
  public void testFullFlow() {
    // Verifica el flujo completo: depósito, retiro, extracto
    AccountModel account = new AccountModel(5000f, 12f);
    account.deposit(1000f);
    account.withdraw(500f);
    account.monthlyStatement();
    float expectedBalance = 5500f * (1 + (12f / 12 / 100)); // 5515
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe ser correcto tras el flujo completo");
    assertEquals(1, account.numberOfDeposits, "Debe haber 1 consignación");
    assertEquals(1, account.numberOfWithdrawals, "Debe haber 1 retiro");
  }
}

