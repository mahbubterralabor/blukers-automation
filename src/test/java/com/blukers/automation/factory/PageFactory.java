package com.blukers.automation.factory;

import com.blukers.automation.pages.contracts.HomepageContract;
import com.blukers.automation.pages.contracts.LoginPageContract;
import com.blukers.automation.pages.contracts.JobSearchLandingPageContract;
import com.blukers.automation.pages.android.LoginPageAndroid;
import com.blukers.automation.pages.android.HomePageAndroid;
import com.blukers.automation.pages.android.JobSearchLandingPageAndroid;

import com.blukers.automation.config.Platform;
import com.blukers.automation.driver.DriverManager;
import com.blukers.automation.pages.iOS.HomePageIos;


public final class PageFactory {
    private PageFactory(){}

    public static HomepageContract getHomePage(){
        return switch (detectPlatform()){
            case ANDROID -> new HomePageAndroid();
            case IOS -> throw new UnsupportedOperationException("LoginPage iOS implementation is not added yet.");
        };
    }

    public static LoginPageContract getLoginPage(){
        return switch (detectPlatform()){
            case ANDROID -> new LoginPageAndroid();
            case IOS -> throw new UnsupportedOperationException("iOS implementation is not ready yet");
        };
    }

    public static JobSearchLandingPageContract getJobSearchLandingPage(){
        return switch (detectPlatform()){
            case ANDROID -> new JobSearchLandingPageAndroid();
            case IOS -> throw new UnsupportedOperationException("LoginPage iOS implementation is not added yet.");
        };
    }


    private static Platform detectPlatform(){
        Object platformCapability = DriverManager.getDriver().getCapabilities().getCapability("platformName");
        if (platformCapability==null) {
            throw new IllegalStateException("platformName capability is missing in Driver");
        }

        String platFormName = platformCapability.toString().trim().toLowerCase();
        return switch (platFormName){
            case "android"->Platform.ANDROID;
            case "ios"-> Platform.IOS;
            default -> throw new IllegalStateException("Unsupported platform");
        };
    }
}
