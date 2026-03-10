package com.blukers.automation.pages.contracts;

public interface LoginPageContract {
   boolean isLoginScreenVisible();
   void enterEmail(String email);
   void enterPassword(String password);
   boolean isLoginButtonVisible();
   void tapOnLogInButton();
   boolean isLoginButtonEnabled();
}