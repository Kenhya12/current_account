package com.current_account.model;

// Clase base para cuentas bancarias (Modelo en MVC)
public class AccountModel {
  // Atributos protegidos (accesibles por subclases y paquete)
  protected float balance;
  protected int numberOfDeposits = 0;
  protected int numberOfWithdrawals = 0;
  protected float annualRate;
  protected float monthlyCommission = 0;

  // Inicializa saldo y tasa anual
  public AccountModel(float initialBalance, float annualRate) {
    this.balance = initialBalance;
    this.annualRate = annualRate;
  }

  // print: Retorna string con atributos para la Vista
  public String print() {
    return "Saldo: $"
        + balance
        + "\n"
        + "Número de consignaciones: "
        + numberOfDeposits
        + "\n"
        + "Número de retiros: "
        + numberOfWithdrawals
        + "\n"
        + "Tasa anual: "
        + annualRate
        + "%\n"
        + "Comisión mensual: $"
        + monthlyCommission;
  }

  // Getter para saldo
  public float getBalance() {
    return balance;
  }
}
