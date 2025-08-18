package com.current_account;

import com.current_account.controller.AccountController;
import com.current_account.model.AccountModel;
import com.current_account.view.AccountView;

public class App {
  public static void main(String[] args) {
    // Crear Modelo con saldo inicial $5000 y tasa anual 12%
    AccountModel account = new AccountModel(5000f, 12f);
    // Crear Vista
    AccountView view = new AccountView();
    // Crear Controlador
    AccountController controller = new AccountController(account, view);
    // Mostrar detalles iniciales
    controller.showAccountDetails();
    // Consignar $1000
    controller.deposit(1000f);
    // Retirar $500
    controller.withdraw(500f);
    // Aplicar extracto mensual
    controller.monthlyStatement();
    // Mostrar saldo final
    controller.showBalance();
  }
}