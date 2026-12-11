package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.remoteassociationv1.RemoteAssociationConfigurationGet;
import hubitat.zwave.commands.remoteassociationv1.RemoteAssociationConfigurationReport;
import hubitat.zwave.commands.remoteassociationv1.RemoteAssociationConfigurationSet;

import java.util.Map;

/** zwave.remoteAssociationV1: the commands of Z-Wave command class remoteassociationv1, eg: zwave.remoteAssociationV1.remoteAssociationConfigurationGet() */
public abstract class RemoteAssociationV1 {
    public abstract RemoteAssociationConfigurationGet remoteAssociationConfigurationGet();

    public abstract RemoteAssociationConfigurationGet remoteAssociationConfigurationGet(Map<String, Object> properties);

    public abstract RemoteAssociationConfigurationReport remoteAssociationConfigurationReport();

    public abstract RemoteAssociationConfigurationReport remoteAssociationConfigurationReport(Map<String, Object> properties);

    public abstract RemoteAssociationConfigurationSet remoteAssociationConfigurationSet();

    public abstract RemoteAssociationConfigurationSet remoteAssociationConfigurationSet(Map<String, Object> properties);
}
