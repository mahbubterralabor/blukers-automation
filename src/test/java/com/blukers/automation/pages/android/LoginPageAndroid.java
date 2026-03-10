package com.blukers.automation.pages.android;

import com.blukers.automation.config.Platform;
import com.blukers.automation.pages.base.BasePage;
import com.blukers.automation.pages.contracts.LoginPageContract;

/**
 * Android Page Object for Login screen.
 *
 * Expected locator keys in locators/android/LoginPage.json:
 * - emailInput
 * - passwordInput
 * - loginButton
 *
 * Optional (for invalid login assertions):
 * - loginErrorMessage   (or rename, but keep in sync with this class)
 */
public class LoginPageAndroid extends BasePage implements LoginPageContract {

    private static final String PAGE_NAME = "LoginPage";

    public LoginPageAndroid() {
        super(PAGE_NAME, Platform.ANDROID);
    }

    /* ------------------ Screen state ------------------ */
    @Override
    public boolean isLoginScreenVisible() {
        return isDisplayed("emailInput");
    }

    /* ------------------ Actions ------------------ */
    @Override
    public void enterEmail(String email) {
        adbType("emailInput", email);
    }
    @Override
    public void enterPassword(String password) {
        adbType("passwordInput", password);
    }


    @Override
    public boolean isLoginButtonVisible() {
        return false;
    }

    @Override
    public void tapOnLogInButton() {
        click("loginButton");
    }

    /* ------------------ Button state ------------------ */
    @Override
    public boolean isLoginButtonEnabled() {
        return isEnabled("loginButton");
    }

    /* ------------------ Error handling ------------------ */

    public boolean isLoginErrorMessageVisible() {
        return isDisplayed("loginErrorMessage");
    }

    public String getLoginErrorMessageText() {
        return getText("loginErrorMessage");
    }
}