package com.current_account.view;

import com.current_account.model.AccountModel;

public class AccountView {
  public void showAccount(AccountModel account) {
    System.out.println(account.print());
  }

  public void showBalance(AccountModel account) {
    System.out.println("Saldo actual: $" + account.getBalance());
  }
}
