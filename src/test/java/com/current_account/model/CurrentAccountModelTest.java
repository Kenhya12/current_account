package com.current_account.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CurrentAccountModelTest {
  @Test
  public void testInitialOverdraft() {
    CurrentAccountModel account = new CurrentAccountModel(5000f, 12f);
    assertEquals(0f, account.getOverdraft(), 0.001f, "El sobregiro debe iniciar en 0");
  }

  @Test
  public void testDepositReducesOverdraft() {
    CurrentAccountModel account = new CurrentAccountModel(1000f, 12f);
    account.withdraw(2000f); // Saldo = 0, Sobregiro = 1000
    account.deposit(500f); // Sobregiro = 500
    assertEquals(0f, account.getBalance(), 0.001f, "El saldo debe permanecer en 0");
    assertEquals(500f, account.getOverdraft(), 0.001f, "El sobregiro debe reducirse a 500");
    assertEquals(1, account.numberOfDeposits, "El número de consignaciones debe ser 1");
  }

  @Test
  public void testDepositClearsOverdraftAndIncreasesBalance() {
    CurrentAccountModel account = new CurrentAccountModel(1000f, 12f);
    account.withdraw(2000f); // Saldo = 0, Sobregiro = 1000
    account.deposit(1500f); // Sobregiro = 0, Saldo = 500
    assertEquals(500f, account.getBalance(), 0.001f, "El saldo debe ser 500");
    assertEquals(0f, account.getOverdraft(), 0.001f, "El sobregiro debe ser 0");
    assertEquals(1, account.numberOfDeposits, "El número de consignaciones debe ser 1");
  }

  @Test
  public void testWithdrawWithOverdraft() {
    CurrentAccountModel account = new CurrentAccountModel(1000f, 12f);
    account.withdraw(2000f); // Saldo = 0, Sobregiro = 1000
    assertEquals(0f, account.getBalance(), 0.001f, "El saldo debe ser 0");
    assertEquals(1000f, account.getOverdraft(), 0.001f, "El sobregiro debe ser 1000");
    assertEquals(1, account.numberOfWithdrawals, "El número de retiros debe ser 1");
  }

  @Test
  public void testMonthlyStatement() {
    CurrentAccountModel account = new CurrentAccountModel(5500f, 12f);
    account.monthlyStatement();
    float expectedBalance = 5500f * (1 + (12f / 12 / 100)); // 5515
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe incluir el interés mensual");
    assertEquals(0f, account.getOverdraft(), 0.001f, "El sobregiro debe permanecer en 0");
  }

  @Test
  public void testPrintReturnsCorrectValues() {
    CurrentAccountModel account = new CurrentAccountModel(1000f, 12f);
    account.deposit(1000f);
    account.withdraw(1500f); // Saldo = 500, Sobregiro = 0
    String expected = "Saldo: $1500.0\n" +
                     "Comisión mensual: $0.0\n" +
                     "Número de transacciones: 2\n" +
                     "Sobregiro: $0.0";
    assertEquals(expected, account.print(), "El método print debe retornar los valores correctos");
  }

  @Test
  public void testFullFlow() {
    CurrentAccountModel account = new CurrentAccountModel(5000f, 12f);
    account.deposit(1000f); // Saldo = 6000
    account.withdraw(500f); // Saldo = 5500
    account.monthlyStatement(); // Saldo = 5515
    float expectedBalance = 5500f * (1 + (12f / 12 / 100)); // 5515
    assertEquals(expectedBalance, account.getBalance(), 0.001f, "El saldo debe ser correcto");
    assertEquals(1, account.numberOfDeposits, "Debe haber 1 consignación");
    assertEquals(1, account.numberOfWithdrawals, "Debe haber 1 retiro");
    assertEquals(0f, account.getOverdraft(), 0.001f, "El sobregiro debe ser 0");
  }

  @Test
  public void testLargeOverdraftAndDeposit() {
    CurrentAccountModel account = new CurrentAccountModel(5000f, 12f);
    account.withdraw(10000f); // Saldo = 0, Sobregiro = 5000
    account.deposit(6000f); // Sobregiro = 0, Saldo = 1000
    String expected = "Saldo: $1000.0\n" +
                     "Comisión mensual: $0.0\n" +
                     "Número de transacciones: 2\n" +
                     "Sobregiro: $0.0";
    assertEquals(1000f, account.getBalance(), 0.001f, "El saldo debe ser 1000");
    assertEquals(0f, account.getOverdraft(), 0.001f, "El sobregiro debe ser 0");
    assertEquals(expected, account.print(), "El método print debe retornar los valores correctos");
  }
}