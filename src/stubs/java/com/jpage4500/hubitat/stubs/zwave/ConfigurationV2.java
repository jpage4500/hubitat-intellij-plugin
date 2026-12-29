package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.configurationv2.ConfigurationBulkGet;
import hubitat.zwave.commands.configurationv2.ConfigurationBulkReport;
import hubitat.zwave.commands.configurationv2.ConfigurationBulkSet;
import hubitat.zwave.commands.configurationv2.ConfigurationGet;
import hubitat.zwave.commands.configurationv2.ConfigurationReport;
import hubitat.zwave.commands.configurationv2.ConfigurationSet;

import java.util.Map;

/** zwave.configurationV2: the commands of Z-Wave command class configurationv2, eg: zwave.configurationV2.configurationBulkGet() */
public abstract class ConfigurationV2 {
    public abstract ConfigurationBulkGet configurationBulkGet();

    public abstract ConfigurationBulkGet configurationBulkGet(Map<String, Object> properties);

    public abstract ConfigurationBulkReport configurationBulkReport();

    public abstract ConfigurationBulkReport configurationBulkReport(Map<String, Object> properties);

    public abstract ConfigurationBulkSet configurationBulkSet();

    public abstract ConfigurationBulkSet configurationBulkSet(Map<String, Object> properties);

    public abstract ConfigurationGet configurationGet();

    public abstract ConfigurationGet configurationGet(Map<String, Object> properties);

    public abstract ConfigurationReport configurationReport();

    public abstract ConfigurationReport configurationReport(Map<String, Object> properties);

    public abstract ConfigurationSet configurationSet();

    public abstract ConfigurationSet configurationSet(Map<String, Object> properties);
}
