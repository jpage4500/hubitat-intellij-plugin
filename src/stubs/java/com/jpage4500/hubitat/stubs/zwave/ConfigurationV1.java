package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.configurationv1.ConfigurationGet;
import hubitat.zwave.commands.configurationv1.ConfigurationReport;
import hubitat.zwave.commands.configurationv1.ConfigurationSet;

import java.util.Map;

/** zwave.configurationV1: the commands of Z-Wave command class configurationv1, eg: zwave.configurationV1.configurationGet() */
public abstract class ConfigurationV1 {
    public abstract ConfigurationGet configurationGet();

    public abstract ConfigurationGet configurationGet(Map<String, Object> properties);

    public abstract ConfigurationReport configurationReport();

    public abstract ConfigurationReport configurationReport(Map<String, Object> properties);

    public abstract ConfigurationSet configurationSet();

    public abstract ConfigurationSet configurationSet(Map<String, Object> properties);
}
