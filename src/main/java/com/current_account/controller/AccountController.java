package com.current_account.controller;

import com.current_account.model.AccountModel;
import com.current_account.view.AccountView;

public class AccountController {
  private AccountModel account;
  private AccountView view;

  public AccountController(AccountModel account, AccountView view) {
    this.account = account;
    this.view = view;
  }
  // Métodos para interactuar con la Vista
  public void showAccountDetails() {
    view.showAccount(account);
  }

  // Método para mostrar el saldo
  public void deposit(float amount) {
    account.deposit(amount);
    view.showBalance(account);
  }

  // Realiza un retiro y muestra el nuevo saldo
  public void withdraw(float amount) {
    account.withdraw(amount);
    view.showBalance(account);
  }

  // Aplica el extracto mensual y muestra los detalles
  public void monthlyStatement() {
    account.monthlyStatement();
    view.showAccount(account);
  }

  // Muestra el saldo actual
  public void showBalance() {
    view.showBalance(account);
  }
}
