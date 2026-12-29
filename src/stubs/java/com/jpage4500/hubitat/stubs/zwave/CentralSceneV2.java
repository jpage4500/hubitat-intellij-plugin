package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.centralscenev2.CentralSceneNotification;
import hubitat.zwave.commands.centralscenev2.CentralSceneSupportedGet;
import hubitat.zwave.commands.centralscenev2.CentralSceneSupportedReport;

import java.util.Map;

/** zwave.centralSceneV2: the commands of Z-Wave command class centralscenev2, eg: zwave.centralSceneV2.centralSceneNotification() */
public abstract class CentralSceneV2 {
    public abstract CentralSceneNotification centralSceneNotification();

    public abstract CentralSceneNotification centralSceneNotification(Map<String, Object> properties);

    public abstract CentralSceneSupportedGet centralSceneSupportedGet();

    public abstract CentralSceneSupportedGet centralSceneSupportedGet(Map<String, Object> properties);

    public abstract CentralSceneSupportedReport centralSceneSupportedReport();

    public abstract CentralSceneSupportedReport centralSceneSupportedReport(Map<String, Object> properties);
}
