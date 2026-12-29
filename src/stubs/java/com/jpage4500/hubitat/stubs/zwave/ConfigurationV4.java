package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.configurationv4.ConfigurationBulkGet;
import hubitat.zwave.commands.configurationv4.ConfigurationBulkReport;
import hubitat.zwave.commands.configurationv4.ConfigurationBulkSet;
import hubitat.zwave.commands.configurationv4.ConfigurationDefaultReset;
import hubitat.zwave.commands.configurationv4.ConfigurationGet;
import hubitat.zwave.commands.configurationv4.ConfigurationInfoGet;
import hubitat.zwave.commands.configurationv4.ConfigurationInfoReport;
import hubitat.zwave.commands.configurationv4.ConfigurationNameGet;
import hubitat.zwave.commands.configurationv4.ConfigurationNameReport;
import hubitat.zwave.commands.configurationv4.ConfigurationPropertiesGet;
import hubitat.zwave.commands.configurationv4.ConfigurationPropertiesReport;
import hubitat.zwave.commands.configurationv4.ConfigurationReport;
import hubitat.zwave.commands.configurationv4.ConfigurationSet;

import java.util.Map;

/** zwave.configurationV4: the commands of Z-Wave command class configurationv4, eg: zwave.configurationV4.configurationBulkGet() */
public abstract class ConfigurationV4 {
    public abstract ConfigurationBulkGet configurationBulkGet();

    public abstract ConfigurationBulkGet configurationBulkGet(Map<String, Object> properties);

    public abstract ConfigurationBulkReport configurationBulkReport();

    public abstract ConfigurationBulkReport configurationBulkReport(Map<String, Object> properties);

    public abstract ConfigurationBulkSet configurationBulkSet();

    public abstract ConfigurationBulkSet configurationBulkSet(Map<String, Object> properties);

    public abstract ConfigurationDefaultReset configurationDefaultReset();

    public abstract ConfigurationDefaultReset configurationDefaultReset(Map<String, Object> properties);

    public abstract ConfigurationGet configurationGet();

    public abstract ConfigurationGet configurationGet(Map<String, Object> properties);

    public abstract ConfigurationInfoGet configurationInfoGet();

    public abstract ConfigurationInfoGet configurationInfoGet(Map<String, Object> properties);

    public abstract ConfigurationInfoReport configurationInfoReport();

    public abstract ConfigurationInfoReport configurationInfoReport(Map<String, Object> properties);

    public abstract ConfigurationNameGet configurationNameGet();

    public abstract ConfigurationNameGet configurationNameGet(Map<String, Object> properties);

    public abstract ConfigurationNameReport configurationNameReport();

    public abstract ConfigurationNameReport configurationNameReport(Map<String, Object> properties);

    public abstract ConfigurationPropertiesGet configurationPropertiesGet();

    public abstract ConfigurationPropertiesGet configurationPropertiesGet(Map<String, Object> properties);

    public abstract ConfigurationPropertiesReport configurationPropertiesReport();

    public abstract ConfigurationPropertiesReport configurationPropertiesReport(Map<String, Object> properties);

    public abstract ConfigurationReport configurationReport();

    public abstract ConfigurationReport configurationReport(Map<String, Object> properties);

    public abstract ConfigurationSet configurationSet();

    public abstract ConfigurationSet configurationSet(Map<String, Object> properties);
}
