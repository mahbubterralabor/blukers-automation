package com.blukers.automation.pages.android;
import com.blukers.automation.config.Platform;
import com.blukers.automation.pages.base.BasePage;
import com.blukers.automation.pages.contracts.JobSearchLandingPageContract;

public class JobSearchLandingPageAndroid extends BasePage implements JobSearchLandingPageContract {

    public JobSearchLandingPageAndroid(){
        super("JobSearchLandingPage",Platform.ANDROID);
    }


    public boolean isJobSearchPageVisibile(){
        return isDisplayed("ExploreJobs");
    }
}
