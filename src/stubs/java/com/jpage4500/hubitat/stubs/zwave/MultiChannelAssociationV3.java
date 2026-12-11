package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationGet;
import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationGroupingsGet;
import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationGroupingsReport;
import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationRemove;
import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationReport;
import hubitat.zwave.commands.multichannelassociationv3.MultiChannelAssociationSet;

import java.util.Map;

/** zwave.multiChannelAssociationV3: the commands of Z-Wave command class multichannelassociationv3, eg: zwave.multiChannelAssociationV3.multiChannelAssociationGet() */
public abstract class MultiChannelAssociationV3 {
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
