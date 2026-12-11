package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationv1.AssociationGet;
import hubitat.zwave.commands.associationv1.AssociationGroupingsGet;
import hubitat.zwave.commands.associationv1.AssociationGroupingsReport;
import hubitat.zwave.commands.associationv1.AssociationRemove;
import hubitat.zwave.commands.associationv1.AssociationReport;
import hubitat.zwave.commands.associationv1.AssociationSet;

import java.util.Map;

/** zwave.associationV1: the commands of Z-Wave command class associationv1, eg: zwave.associationV1.associationGet() */
public abstract class AssociationV1 {
    public abstract AssociationGet associationGet();

    public abstract AssociationGet associationGet(Map<String, Object> properties);

    public abstract AssociationGroupingsGet associationGroupingsGet();

    public abstract AssociationGroupingsGet associationGroupingsGet(Map<String, Object> properties);

    public abstract AssociationGroupingsReport associationGroupingsReport();

    public abstract AssociationGroupingsReport associationGroupingsReport(Map<String, Object> properties);

    public abstract AssociationRemove associationRemove();

    public abstract AssociationRemove associationRemove(Map<String, Object> properties);

    public abstract AssociationReport associationReport();

    public abstract AssociationReport associationReport(Map<String, Object> properties);

    public abstract AssociationSet associationSet();

    public abstract AssociationSet associationSet(Map<String, Object> properties);
}
