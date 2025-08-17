package com.currentaccount.controller;

import com.currentaccount.model.AccountModel;
import com.currentaccount.view.AccountView;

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
