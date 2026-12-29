package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationGet;
import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationGroupingsGet;
import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationGroupingsReport;
import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationRemove;
import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationReport;
import hubitat.zwave.commands.multichannelassociationv4.MultiChannelAssociationSet;

import java.util.Map;

/** zwave.multiChannelAssociationV4: the commands of Z-Wave command class multichannelassociationv4, eg: zwave.multiChannelAssociationV4.multiChannelAssociationGet() */
public abstract class MultiChannelAssociationV4 {
    public abstract MultiChannelAssociationGet multiChannelAssociationGet();

    public abstract MultiChannelAssociationGet multiChannelAssociationGet(Map<String, Object> properties);

    public abstract MultiChannelAssociationGroupingsGet multiChannelAssociationGroupingsGet();

    public abstract MultiChannelAssociationGroupingsGet multiChannelAssociationGroupingsGet(Map<String, Object> properties);

    public abstract MultiChannelAssociationGroupingsReport multiChannelAssociationGroupingsReport();

    public abstract MultiChannelAssociationGroupingsReport multiChannelAssociationGroupingsReport(Map<String, Object> properties);

    public abstract MultiChannelAssociationRemove multiChannelAssociationRemove();

    public abstract MultiChannelAssociationRemove multiChannelAssociationRemove(Map<String, Object> properties);

    public abstract MultiChannelAssociationReport multiChannelAssociationReport();

    public abstract MultiChannelAssociationReport multiChannelAssociationReport(Map<String, Object> properties);

    public abstract MultiChannelAssociationSet multiChannelAssociationSet();

    public abstract MultiChannelAssociationSet multiChannelAssociationSet(Map<String, Object> properties);
}
