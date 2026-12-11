package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneNumberSupportedGet;
import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneStateGet;
import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneStateReport;
import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneSupportedReport;
import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneTypeGet;
import hubitat.zwave.commands.securitypanelzonev1.SecurityPanelZoneTypeReport;

import java.util.Map;

/** zwave.securityPanelZoneV1: the commands of Z-Wave command class securitypanelzonev1, eg: zwave.securityPanelZoneV1.securityPanelZoneNumberSupportedGet() */
public abstract class SecurityPanelZoneV1 {
    public abstract SecurityPanelZoneNumberSupportedGet securityPanelZoneNumberSupportedGet();

    public abstract SecurityPanelZoneNumberSupportedGet securityPanelZoneNumberSupportedGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneStateGet securityPanelZoneStateGet();

    public abstract SecurityPanelZoneStateGet securityPanelZoneStateGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneStateReport securityPanelZoneStateReport();

    public abstract SecurityPanelZoneStateReport securityPanelZoneStateReport(Map<String, Object> properties);

    public abstract SecurityPanelZoneSupportedReport securityPanelZoneSupportedReport();

    public abstract SecurityPanelZoneSupportedReport securityPanelZoneSupportedReport(Map<String, Object> properties);

    public abstract SecurityPanelZoneTypeGet securityPanelZoneTypeGet();

    public abstract SecurityPanelZoneTypeGet securityPanelZoneTypeGet(Map<String, Object> properties);

    public abstract SecurityPanelZoneTypeReport securityPanelZoneTypeReport();

    public abstract SecurityPanelZoneTypeReport securityPanelZoneTypeReport(Map<String, Object> properties);
}
