package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.ipconfigurationv1.IpConfigurationGet;
import hubitat.zwave.commands.ipconfigurationv1.IpConfigurationRelease;
import hubitat.zwave.commands.ipconfigurationv1.IpConfigurationRenew;
import hubitat.zwave.commands.ipconfigurationv1.IpConfigurationReport;
import hubitat.zwave.commands.ipconfigurationv1.IpConfigurationSet;

import java.util.Map;

/** zwave.ipConfigurationV1: the commands of Z-Wave command class ipconfigurationv1, eg: zwave.ipConfigurationV1.ipConfigurationGet() */
public abstract class IpConfigurationV1 {
    public abstract IpConfigurationGet ipConfigurationGet();

    public abstract IpConfigurationGet ipConfigurationGet(Map<String, Object> properties);

    public abstract IpConfigurationRelease ipConfigurationRelease();

    public abstract IpConfigurationRelease ipConfigurationRelease(Map<String, Object> properties);

    public abstract IpConfigurationRenew ipConfigurationRenew();

    public abstract IpConfigurationRenew ipConfigurationRenew(Map<String, Object> properties);

    public abstract IpConfigurationReport ipConfigurationReport();

    public abstract IpConfigurationReport ipConfigurationReport(Map<String, Object> properties);

    public abstract IpConfigurationSet ipConfigurationSet();

    public abstract IpConfigurationSet ipConfigurationSet(Map<String, Object> properties);
}
