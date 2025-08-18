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

  public void showAccountDetails() {
    view.showAccount(account);
  }

  public void showBalance() {
    view.showBalance(account);
  }
}
