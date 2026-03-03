package com.blukers.automation.config.platform.ios;

public class IOSConfig {

    private final String bundleId;

    // Real device details
    private final String deviceName;
    private final String platformVersion;
    private final String udid;

    // Xcode signing / WDA config
    private final String xcodeOrgId;
    private final String xcodeSigningId;
    private final String updatedWdaBundleId;
    private boolean useNewWda = false;
    
    public IOSConfig(
            String bundleId,
            String deviceName,
            String platformVersion,
            String udid,
            String xcodeOrgId,
            String xcodeSigningId,
            String updatedWdaBundleId,
            boolean useNewWda
    ) {
        this.bundleId = bundleId;
        this.deviceName = deviceName;
        this.platformVersion = platformVersion;
        this.udid = udid;
        this.xcodeOrgId = xcodeOrgId;
        this.xcodeSigningId = xcodeSigningId;
        this.updatedWdaBundleId = updatedWdaBundleId;
        this.useNewWda = useNewWda;
    }

    public String getBundleId() {
        return bundleId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public String getPlatformVersion() {
        return platformVersion;
    }
    
    public String getUdid() {
        return udid;
    }

    public String getXcodeOrgId() {
        return xcodeOrgId;
    }

    public String getXcodeSigningId() {
        return xcodeSigningId;
    }

    public String getUpdatedWdaBundleId() {
        return updatedWdaBundleId;
    }

    public boolean isUseNewWda() {
        return useNewWda;
    }
}