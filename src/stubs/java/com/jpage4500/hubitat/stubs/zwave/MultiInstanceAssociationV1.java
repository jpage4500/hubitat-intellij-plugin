package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationGet;
import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationGroupingsGet;
import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationGroupingsReport;
import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationRemove;
import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationReport;
import hubitat.zwave.commands.multiinstanceassociationv1.MultiInstanceAssociationSet;

import java.util.Map;

/** zwave.multiInstanceAssociationV1: the commands of Z-Wave command class multiinstanceassociationv1, eg: zwave.multiInstanceAssociationV1.multiInstanceAssociationGet() */
public abstract class MultiInstanceAssociationV1 {
    public abstract MultiInstanceAssociationGet multiInstanceAssociationGet();

    public abstract MultiInstanceAssociationGet multiInstanceAssociationGet(Map<String, Object> properties);

    public abstract MultiInstanceAssociationGroupingsGet multiInstanceAssociationGroupingsGet();

    public abstract MultiInstanceAssociationGroupingsGet multiInstanceAssociationGroupingsGet(Map<String, Object> properties);

    public abstract MultiInstanceAssociationGroupingsReport multiInstanceAssociationGroupingsReport();

    public abstract MultiInstanceAssociationGroupingsReport multiInstanceAssociationGroupingsReport(Map<String, Object> properties);

    public abstract MultiInstanceAssociationRemove multiInstanceAssociationRemove();

    public abstract MultiInstanceAssociationRemove multiInstanceAssociationRemove(Map<String, Object> properties);

    public abstract MultiInstanceAssociationReport multiInstanceAssociationReport();

    public abstract MultiInstanceAssociationReport multiInstanceAssociationReport(Map<String, Object> properties);

    public abstract MultiInstanceAssociationSet multiInstanceAssociationSet();

    public abstract MultiInstanceAssociationSet multiInstanceAssociationSet(Map<String, Object> properties);
}
