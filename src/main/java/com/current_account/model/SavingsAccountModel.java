package com.current_account.model;

public class SavingsAccountModel extends AccountModel {
  // Atributo para determinar si la cuenta está activa
    protected boolean active;

  // Constructor que inicializa saldo, tasa anual y verifica si la cuenta está activa
    public SavingsAccountModel(float initialBalance, float annualRate) {
    super(initialBalance, annualRate);
    this.active = (initialBalance >= 10000);
    }

  // Consignar: solo si la cuenta está activa
    @Override
    public void deposit(float amount) {
    if (!active) {
        throw new IllegalStateException("La cuenta está inactiva, no se puede consignar");
    }
    super.deposit(amount);
    updateActiveStatus();
    }

  // Retirar: solo si la cuenta está activa
    @Override
    public void withdraw(float amount) {
    if (!active) {
        throw new IllegalStateException("La cuenta está inactiva, no se puede retirar");
    }
    super.withdraw(amount);
    updateActiveStatus();
    }

  // Extracto mensual: cobra $1000 por cada retiro adicional si hay más de 4
    @Override
    public void monthlyStatement() {
    if (numberOfWithdrawals > 4) {
      monthlyCommission += 1000 * (numberOfWithdrawals - 4);
    }
    super.monthlyStatement();
    updateActiveStatus();
    }

  // Imprimir: retorna saldo, comisión mensual y total de transacciones
    @Override
    public String print() {
    int totalTransactions = numberOfDeposits + numberOfWithdrawals;
    return "Saldo: $" + balance + "\n" +
            "Comisión mensual: $" + monthlyCommission + "\n" +
            "Número de transacciones: " + totalTransactions;
    }

  // Método auxiliar para actualizar el estado de la cuenta
    private void updateActiveStatus() {
    active = (balance >= 10000);
    }

  // Getter para active (para pruebas)
    public boolean isActive() {
    return active;
    }
}