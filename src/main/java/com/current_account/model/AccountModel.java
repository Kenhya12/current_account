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
  /*public AccountModel(float initialBalance, float annualRate) {
    this.balance = initialBalance;
    this.annualRate = annualRate;
  }*/

  // Inicializa saldo y tasa anual con validaciones
  public AccountModel(float initialBalance, float annualRate) {
    if (initialBalance < 0 || annualRate < 0) {
      throw new IllegalArgumentException("Saldo inicial o tasa anual no pueden ser negativos");
    }
    this.balance = initialBalance;
    this.annualRate = annualRate;
  }

  // Consigna dinero y actualiza el contador
  public void deposit(float amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("El monto a consignar debe ser positivo");
    }
    balance += amount;
    numberOfDeposits++;
  }

  // Retira dinero si no supera el saldo y actualiza el contador
  public void withdraw(float amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("El monto a retirar debe ser positivo");
    }
    if (amount > balance) {
      throw new IllegalArgumentException("El monto a retirar no puede superar el saldo");
    }
    balance -= amount;
    numberOfWithdrawals++;
  }

  // Calcula el interés mensual y actualiza el saldo
  public void calculateMonthlyInterest() {
    float monthlyRate = annualRate / 12 / 100; // Tasa mensual: 12% / 12 = 1% = 0.01
    float interest = balance * monthlyRate;
    balance += interest;
  }

  // Resta la comisión mensual y calcula el interés
  public void monthlyStatement() {
    if (monthlyCommission < 0) {
      throw new IllegalArgumentException("La comisión mensual no puede ser negativa");
    }
    balance -= monthlyCommission;
    calculateMonthlyInterest();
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
