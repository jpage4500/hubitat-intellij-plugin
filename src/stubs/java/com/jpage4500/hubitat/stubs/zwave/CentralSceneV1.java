package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.centralscenev1.CentralSceneNotification;
import hubitat.zwave.commands.centralscenev1.CentralSceneSupportedGet;
import hubitat.zwave.commands.centralscenev1.CentralSceneSupportedReport;

import java.util.Map;

/** zwave.centralSceneV1: the commands of Z-Wave command class centralscenev1, eg: zwave.centralSceneV1.centralSceneNotification() */
public abstract class CentralSceneV1 {
    public abstract CentralSceneNotification centralSceneNotification();

    public abstract CentralSceneNotification centralSceneNotification(Map<String, Object> properties);

    public abstract CentralSceneSupportedGet centralSceneSupportedGet();

    public abstract CentralSceneSupportedGet centralSceneSupportedGet(Map<String, Object> properties);

    public abstract CentralSceneSupportedReport centralSceneSupportedReport();

    public abstract CentralSceneSupportedReport centralSceneSupportedReport(Map<String, Object> properties);
}
