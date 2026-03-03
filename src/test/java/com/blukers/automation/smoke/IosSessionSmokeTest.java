package com.blukers.automation.smoke;
import com.blukers.automation.config.ConfigLoader;
import com.blukers.automation.config.FrameworkConfig;
import com.blukers.automation.driver.DriverFactory;

import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IosSessionSmokeTest {
    private AppiumDriver driver;

    @BeforeMethod
    public void setUp(){
        FrameworkConfig config = ConfigLoader.load();
        driver = DriverFactory.createDriver(config);

        System.out.println("Session created successfully");
        System.out.println("Session ID : "+driver.getSessionId());
    }

    @Test
    public void verifySessionIsActive(){
        System.out.println("Current Session ID : "+driver.getSessionId());
        System.out.println("Platform : "+driver.getCapabilities().getCapability("platformName"));
        System.out.println("Automation name : "+driver.getCapabilities().getCapability("automationName"));

        assert driver.getSessionId() !=null;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
            System.out.println("Session closed successfully");
        }
    }
}
