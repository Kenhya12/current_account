package com.current_account.model;

public class CurrentAccountModel extends AccountModel {
  // Atributo para sobregiro, inicializado en 0
    protected float overdraft;

  // Constructor que inicializa saldo y tasa anual
    public CurrentAccountModel(float initialBalance, float annualRate) {
    super(initialBalance, annualRate);
    this.overdraft = 0f;
    }

  // Consigna dinero, reduciendo primero el sobregiro si existe
    @Override
    public void deposit(float amount) {
    validatePositiveAmount(amount, "consignar");
    if (overdraft > 0) {
        float remainingAmount = reduceOverdraft(amount);
        if (remainingAmount > 0) {
        super.deposit(remainingAmount);
        }
    } else {
        super.deposit(amount);
    }
}

  // Retira dinero, permitiendo sobregiro si el monto excede el saldo
    @Override
    public void withdraw(float amount) {
    validatePositiveAmount(amount, "retirar");
    if (amount <= balance) {
        super.withdraw(amount);
    } else {
        overdraft += (amount - balance);
        balance = 0f;
        numberOfWithdrawals++;
    }
    }

  // Aplica el extracto mensual, invocando el método heredado
    @Override
    public void monthlyStatement() {
    super.monthlyStatement();
    }

  // Retorna los detalles de la cuenta, incluyendo transacciones y sobregiro
    @Override
    public String print() {
    int totalTransactions = numberOfDeposits + numberOfWithdrawals;
    return String.format("Saldo: $%.1f\n" +
                        "Comisión mensual: $%.1f\n" +
                        "Número de transacciones: %d\n" +
                        "Sobregiro: $%.1f",
                        balance, monthlyCommission, totalTransactions, overdraft);
    }

  // Getter para sobregiro (para pruebas)
    public float getOverdraft() {
    return overdraft;
    }

  // Valida que el monto sea positivo, lanza excepción si no lo es
    private void validatePositiveAmount(float amount, String action) {
    if (amount <= 0) {
        throw new IllegalArgumentException("El monto a " + action + " debe ser positivo");
    }
    }

  // Reduce el sobregiro con el monto proporcionado, retorna el monto restante
    private float reduceOverdraft(float amount) {
    if (amount >= overdraft) {
        float remaining = amount - overdraft;
        overdraft = 0f;
        return remaining;
    }
    overdraft -= amount;
    return 0f;
    }
}