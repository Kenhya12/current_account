package com.currentaccount.view;

import com.currentaccount.model.AccountModel;

public class AccountView {
  public void showAccount(AccountModel account) {
    System.out.println(account.print());
  }

  public void showBalance(AccountModel account) {
    System.out.println("Saldo actual: $" + account.getBalance());
  }
}
