package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multichannelv3.MultiChannelCapabilityGet;
import hubitat.zwave.commands.multichannelv3.MultiChannelCapabilityReport;
import hubitat.zwave.commands.multichannelv3.MultiChannelCmdEncap;
import hubitat.zwave.commands.multichannelv3.MultiChannelEndPointFind;
import hubitat.zwave.commands.multichannelv3.MultiChannelEndPointFindReport;
import hubitat.zwave.commands.multichannelv3.MultiChannelEndPointGet;
import hubitat.zwave.commands.multichannelv3.MultiChannelEndPointReport;

import java.util.Map;

/** zwave.multiChannelV3: the commands of Z-Wave command class multichannelv3, eg: zwave.multiChannelV3.multiChannelCapabilityGet() */
public abstract class MultiChannelV3 {
    public abstract MultiChannelCapabilityGet multiChannelCapabilityGet();

    public abstract MultiChannelCapabilityGet multiChannelCapabilityGet(Map<String, Object> properties);

    public abstract MultiChannelCapabilityReport multiChannelCapabilityReport();

    public abstract MultiChannelCapabilityReport multiChannelCapabilityReport(Map<String, Object> properties);

    public abstract MultiChannelCmdEncap multiChannelCmdEncap();

    public abstract MultiChannelCmdEncap multiChannelCmdEncap(Map<String, Object> properties);

    public abstract MultiChannelEndPointFind multiChannelEndPointFind();

    public abstract MultiChannelEndPointFind multiChannelEndPointFind(Map<String, Object> properties);

    public abstract MultiChannelEndPointFindReport multiChannelEndPointFindReport();

    public abstract MultiChannelEndPointFindReport multiChannelEndPointFindReport(Map<String, Object> properties);

    public abstract MultiChannelEndPointGet multiChannelEndPointGet();

    public abstract MultiChannelEndPointGet multiChannelEndPointGet(Map<String, Object> properties);

    public abstract MultiChannelEndPointReport multiChannelEndPointReport();

    public abstract MultiChannelEndPointReport multiChannelEndPointReport(Map<String, Object> properties);
}
