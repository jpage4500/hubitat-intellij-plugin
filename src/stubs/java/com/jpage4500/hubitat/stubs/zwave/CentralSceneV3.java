package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.centralscenev3.CentralSceneConfigurationGet;
import hubitat.zwave.commands.centralscenev3.CentralSceneConfigurationReport;
import hubitat.zwave.commands.centralscenev3.CentralSceneConfigurationSet;
import hubitat.zwave.commands.centralscenev3.CentralSceneNotification;
import hubitat.zwave.commands.centralscenev3.CentralSceneSupportedGet;
import hubitat.zwave.commands.centralscenev3.CentralSceneSupportedReport;

import java.util.Map;

/** zwave.centralSceneV3: the commands of Z-Wave command class centralscenev3, eg: zwave.centralSceneV3.centralSceneConfigurationGet() */
public abstract class CentralSceneV3 {
    public abstract CentralSceneConfigurationGet centralSceneConfigurationGet();

    public abstract CentralSceneConfigurationGet centralSceneConfigurationGet(Map<String, Object> properties);

    public abstract CentralSceneConfigurationReport centralSceneConfigurationReport();

    public abstract CentralSceneConfigurationReport centralSceneConfigurationReport(Map<String, Object> properties);

    public abstract CentralSceneConfigurationSet centralSceneConfigurationSet();

    public abstract CentralSceneConfigurationSet centralSceneConfigurationSet(Map<String, Object> properties);

    public abstract CentralSceneNotification centralSceneNotification();

    public abstract CentralSceneNotification centralSceneNotification(Map<String, Object> properties);

    public abstract CentralSceneSupportedGet centralSceneSupportedGet();

    public abstract CentralSceneSupportedGet centralSceneSupportedGet(Map<String, Object> properties);

    public abstract CentralSceneSupportedReport centralSceneSupportedReport();

    public abstract CentralSceneSupportedReport centralSceneSupportedReport(Map<String, Object> properties);
}
