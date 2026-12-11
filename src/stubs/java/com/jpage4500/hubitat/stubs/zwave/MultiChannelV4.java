package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multichannelv4.MultiChannelAggregatedMembersGet;
import hubitat.zwave.commands.multichannelv4.MultiChannelAggregatedMembersReport;
import hubitat.zwave.commands.multichannelv4.MultiChannelCapabilityGet;
import hubitat.zwave.commands.multichannelv4.MultiChannelCapabilityReport;
import hubitat.zwave.commands.multichannelv4.MultiChannelCmdEncap;
import hubitat.zwave.commands.multichannelv4.MultiChannelEndPointFind;
import hubitat.zwave.commands.multichannelv4.MultiChannelEndPointFindReport;
import hubitat.zwave.commands.multichannelv4.MultiChannelEndPointGet;
import hubitat.zwave.commands.multichannelv4.MultiChannelEndPointReport;

import java.util.Map;

/** zwave.multiChannelV4: the commands of Z-Wave command class multichannelv4, eg: zwave.multiChannelV4.multiChannelAggregatedMembersGet() */
public abstract class MultiChannelV4 {
    public abstract MultiChannelAggregatedMembersGet multiChannelAggregatedMembersGet();

    public abstract MultiChannelAggregatedMembersGet multiChannelAggregatedMembersGet(Map<String, Object> properties);

    public abstract MultiChannelAggregatedMembersReport multiChannelAggregatedMembersReport();

    public abstract MultiChannelAggregatedMembersReport multiChannelAggregatedMembersReport(Map<String, Object> properties);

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
