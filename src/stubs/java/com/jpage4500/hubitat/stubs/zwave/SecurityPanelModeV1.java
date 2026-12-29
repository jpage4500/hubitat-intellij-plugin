package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.securitypanelmodev1.SecurityPanelModeGet;
import hubitat.zwave.commands.securitypanelmodev1.SecurityPanelModeReport;
import hubitat.zwave.commands.securitypanelmodev1.SecurityPanelModeSet;
import hubitat.zwave.commands.securitypanelmodev1.SecurityPanelModeSupportedGet;
import hubitat.zwave.commands.securitypanelmodev1.SecurityPanelModeSupportedReport;

import java.util.Map;

/** zwave.securityPanelModeV1: the commands of Z-Wave command class securitypanelmodev1, eg: zwave.securityPanelModeV1.securityPanelModeGet() */
public abstract class SecurityPanelModeV1 {
    public abstract SecurityPanelModeGet securityPanelModeGet();

    public abstract SecurityPanelModeGet securityPanelModeGet(Map<String, Object> properties);

    public abstract SecurityPanelModeReport securityPanelModeReport();

    public abstract SecurityPanelModeReport securityPanelModeReport(Map<String, Object> properties);

    public abstract SecurityPanelModeSet securityPanelModeSet();

    public abstract SecurityPanelModeSet securityPanelModeSet(Map<String, Object> properties);

    public abstract SecurityPanelModeSupportedGet securityPanelModeSupportedGet();

    public abstract SecurityPanelModeSupportedGet securityPanelModeSupportedGet(Map<String, Object> properties);

    public abstract SecurityPanelModeSupportedReport securityPanelModeSupportedReport();

    public abstract SecurityPanelModeSupportedReport securityPanelModeSupportedReport(Map<String, Object> properties);
}
