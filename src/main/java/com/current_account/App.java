package com.current_account;

import com.current_account.controller.AccountController;
import com.current_account.model.AccountModel;
import com.current_account.view.AccountView;

public class App {
  public static void main(String[] args) {
    // Crear Modelo
    AccountModel account = new AccountModel(5000f, 12f);
    // Crear Vista
    AccountView view = new AccountView();
    // Crear Controlador
    AccountController controller = new AccountController(account, view);
    // Mostrar detalles
    controller.showAccountDetails();
    // Mostrar saldo
    controller.showBalance();
  }
}
