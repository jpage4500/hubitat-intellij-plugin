package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.securitypanelzonesensorv1.CommandClassSecurityPanelZoneSensorInstalledReport;
import hubitat.zwave.commands.securitypanelzonesensorv1.SecurityPanelZoneSensorInstalledGet;
import hubitat.zwave.commands.securitypanelzonesensorv1.SecurityPanelZoneSensorStateGet;
import hubitat.zwave.commands.securitypanelzonesensorv1.SecurityPanelZoneSensorStateReport;
import hubitat.zwave.commands.securitypanelzonesensorv1.SecurityPanelZoneSensorTypeGet;
import hubitat.zwave.commands.securitypanelzonesensorv1.SecurityPanelZoneSensorTypeReport;

import java.util.Map;

/** zwave.securityPanelZoneSensorV1: the commands of Z-Wave command class securitypanelzonesensorv1, eg: zwave.securityPanelZoneSensorV1.commandClassSecurityPanelZoneSensorInstalledReport() */
public abstract class SecurityPanelZoneSensorV1 {
    public abstract CommandClassSecurityPanelZoneSensorInstalledReport commandClassSecurityPanelZoneSensorInstalledReport();

    public abstract CommandClassSecurityPanelZoneSensorInstalledReport commandClassSecurityPanelZoneSensorInstalledReport(Map<String, Object> properties);

    public abstract SecurityPanelZoneSensorInstalledGet securityPanelZoneSensorInstalledGet();

    public abstract SecurityPanelZoneSensorInstalledGet securityPanelZoneSensorInstalledGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneSensorStateGet securityPanelZoneSensorStateGet();

    public abstract SecurityPanelZoneSensorStateGet securityPanelZoneSensorStateGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneSensorStateReport securityPanelZoneSensorStateReport();

    public abstract SecurityPanelZoneSensorStateReport securityPanelZoneSensorStateReport(Map<String, Object> properties);

    public abstract SecurityPanelZoneSensorTypeGet securityPanelZoneSensorTypeGet();

    public abstract SecurityPanelZoneSensorTypeGet securityPanelZoneSensorTypeGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneSensorTypeReport securityPanelZoneSensorTypeReport();

    public abstract SecurityPanelZoneSensorTypeReport securityPanelZoneSensorTypeReport(Map<String, Object> properties);
}
