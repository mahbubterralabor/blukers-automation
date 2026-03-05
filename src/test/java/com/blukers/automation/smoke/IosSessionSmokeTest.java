package com.blukers.automation.smoke;

import com.blukers.automation.config.ConfigLoader;
import com.blukers.automation.config.FrameworkConfig;
import com.blukers.automation.config.Platform;
import com.blukers.automation.driver.DriverFactory;
import com.blukers.automation.util.Log;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.Locale;

public class IosSessionSmokeTest {

    private AppiumDriver driver;
    private String autBundleId;
    private static final Logger log = Log.get(DriverFactory.class);

    @BeforeMethod
    public void setUp() {
        FrameworkConfig config = ConfigLoader.load();
        autBundleId = (config.getPlatform() == Platform.ANDROID)
                ? config.getAndroid().getAppPackage()
                : config.getIos().getBundleId();

        driver = DriverFactory.createDriver(config);

        System.out.println("Session created successfully");
        System.out.println("Session ID : " + driver.getSessionId());
    }

    @Test
    public void verifySessionIsActive() {
        System.out.println("Current Session ID : " + driver.getSessionId());
        System.out.println("Platform : " + driver.getCapabilities().getCapability("platformName"));
        System.out.println("Automation name : " + driver.getCapabilities().getCapability("appium:automationName"));

        assert driver.getSessionId() != null;
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver == null) return;

        try {
            // Best-effort: close AUT
            if (autBundleId != null && !autBundleId.isBlank() && driver instanceof InteractsWithApps appDriver) {
                try {
                    appDriver.terminateApp(autBundleId);
                } catch (Exception ignored) {
                    // do not block shutdown
                }
            }
        } finally {
            // Always try to quit session
            try {
                driver.quit();
            } catch (Exception ignored) {
            } finally {
                // Only do WDA cleanup for iOS sessions on macOS
                if (isMac() && isIOSSession(driver)) {
                    killMacProcess("xcodebuild");
                    killMacProcess("WebDriverAgent");
                }
            }
        }
    }

    private static boolean isIOSSession(AppiumDriver driver) {
        try {
            Object platformName = driver.getCapabilities().getCapability("platformName");
            return platformName != null && platformName.toString().toLowerCase(java.util.Locale.ROOT).contains("ios");
        } catch (Exception e) {
            return false;
        }
    }

    private static void killMacProcess(String containsText) {
        // Best effort; does nothing if not found
        String cmd = "pkill -f \"" + containsText + "\" || true";
        try {
            Process p = new ProcessBuilder("sh", "-c", cmd).start();
            p.waitFor(3, java.util.concurrent.TimeUnit.SECONDS);
        } catch (Exception ignored) {
        }
    }

    private static boolean isMac() {
        String os = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT);
        return os.contains("mac");
    }

}
