package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.versionv2.VersionCommandClassGet;
import hubitat.zwave.commands.versionv2.VersionCommandClassReport;
import hubitat.zwave.commands.versionv2.VersionGet;
import hubitat.zwave.commands.versionv2.VersionReport;

import java.util.Map;

/** zwave.versionV2: the commands of Z-Wave command class versionv2, eg: zwave.versionV2.versionCommandClassGet() */
public abstract class VersionV2 {
    public abstract VersionCommandClassGet versionCommandClassGet();

    public abstract VersionCommandClassGet versionCommandClassGet(Map<String, Object> properties);

    public abstract VersionCommandClassReport versionCommandClassReport();

    public abstract VersionCommandClassReport versionCommandClassReport(Map<String, Object> properties);

    public abstract VersionGet versionGet();

    public abstract VersionGet versionGet(Map<String, Object> properties);

    public abstract VersionReport versionReport();

    public abstract VersionReport versionReport(Map<String, Object> properties);
}
