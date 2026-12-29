package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.versionv3.VersionCapabilitiesGet;
import hubitat.zwave.commands.versionv3.VersionCapabilitiesReport;
import hubitat.zwave.commands.versionv3.VersionCommandClassGet;
import hubitat.zwave.commands.versionv3.VersionCommandClassReport;
import hubitat.zwave.commands.versionv3.VersionGet;
import hubitat.zwave.commands.versionv3.VersionReport;
import hubitat.zwave.commands.versionv3.VersionZWaveSoftwareGet;
import hubitat.zwave.commands.versionv3.VersionZWaveSoftwareReport;

import java.util.Map;

/** zwave.versionV3: the commands of Z-Wave command class versionv3, eg: zwave.versionV3.versionCapabilitiesGet() */
public abstract class VersionV3 {
    public abstract VersionCapabilitiesGet versionCapabilitiesGet();

    public abstract VersionCapabilitiesGet versionCapabilitiesGet(Map<String, Object> properties);

    public abstract VersionCapabilitiesReport versionCapabilitiesReport();

    public abstract VersionCapabilitiesReport versionCapabilitiesReport(Map<String, Object> properties);

    public abstract VersionCommandClassGet versionCommandClassGet();

    public abstract VersionCommandClassGet versionCommandClassGet(Map<String, Object> properties);

    public abstract VersionCommandClassReport versionCommandClassReport();

    public abstract VersionCommandClassReport versionCommandClassReport(Map<String, Object> properties);

    public abstract VersionGet versionGet();

    public abstract VersionGet versionGet(Map<String, Object> properties);

    public abstract VersionReport versionReport();

    public abstract VersionReport versionReport(Map<String, Object> properties);

    public abstract VersionZWaveSoftwareGet versionZWaveSoftwareGet();

    public abstract VersionZWaveSoftwareGet versionZWaveSoftwareGet(Map<String, Object> properties);

    public abstract VersionZWaveSoftwareReport versionZWaveSoftwareReport();

    public abstract VersionZWaveSoftwareReport versionZWaveSoftwareReport(Map<String, Object> properties);
}
