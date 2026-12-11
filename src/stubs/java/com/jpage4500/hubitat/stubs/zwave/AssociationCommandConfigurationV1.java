package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationcommandconfigurationv1.CommandConfigurationGet;
import hubitat.zwave.commands.associationcommandconfigurationv1.CommandConfigurationReport;
import hubitat.zwave.commands.associationcommandconfigurationv1.CommandConfigurationSet;
import hubitat.zwave.commands.associationcommandconfigurationv1.CommandRecordsSupportedGet;
import hubitat.zwave.commands.associationcommandconfigurationv1.CommandRecordsSupportedReport;

import java.util.Map;

/** zwave.associationCommandConfigurationV1: the commands of Z-Wave command class associationcommandconfigurationv1, eg: zwave.associationCommandConfigurationV1.commandConfigurationGet() */
public abstract class AssociationCommandConfigurationV1 {
    public abstract CommandConfigurationGet commandConfigurationGet();

    public abstract CommandConfigurationGet commandConfigurationGet(Map<String, Object> properties);

    public abstract CommandConfigurationReport commandConfigurationReport();

    public abstract CommandConfigurationReport commandConfigurationReport(Map<String, Object> properties);

    public abstract CommandConfigurationSet commandConfigurationSet();

    public abstract CommandConfigurationSet commandConfigurationSet(Map<String, Object> properties);

    public abstract CommandRecordsSupportedGet commandRecordsSupportedGet();

    public abstract CommandRecordsSupportedGet commandRecordsSupportedGet(Map<String, Object> properties);

    public abstract CommandRecordsSupportedReport commandRecordsSupportedReport();

    public abstract CommandRecordsSupportedReport commandRecordsSupportedReport(Map<String, Object> properties);
}
