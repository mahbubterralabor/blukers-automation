package com.blukers.automation.pages.contracts;

public interface HomepageContract {
    void tapLogin();
    boolean isSignupButtonVisible();
    boolean isLoginButtonDisplayed();
    boolean isLoginButtonNotVisible();
    String getErrorMessage();
    void tapSignup();


}
