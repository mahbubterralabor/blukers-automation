package com.blukers.automation.pages.android;

import com.blukers.automation.config.Platform;
import com.blukers.automation.pages.base.BasePage;
import com.blukers.automation.pages.contracts.HomepageContract;

public class HomePageAndroid extends BasePage implements HomepageContract {

    private static final String PAGE_NAME = "HomePage";

    public HomePageAndroid() {
        super(PAGE_NAME, Platform.ANDROID);
    }

    /* ---------------- Actions ---------------- */
    @Override
    public void tapSignup() { click("signup_button");}

    @Override
    public void tapLogin() {
        click("login_button");
    }

    /* ---------------- State checks ---------------- */
    @Override
    public boolean isSignupButtonVisible() {
        try {
            return isDisplayed("signup_button");
        } catch (Exception e) {
            return false;
        }
    }
    @Override
    public boolean isLoginButtonDisplayed() {
        try {
            return isDisplayed("login_button");
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean isLoginButtonNotVisible() {
        return !isLoginButtonDisplayed();
    }

    @Override
    public String getErrorMessage() {
        try {
            return getText("error_message");
        } catch (Exception e) {
            return null;
        }
    }

}