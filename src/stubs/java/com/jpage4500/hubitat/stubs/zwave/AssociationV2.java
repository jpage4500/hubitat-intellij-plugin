package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationv2.AssociationGet;
import hubitat.zwave.commands.associationv2.AssociationGroupingsGet;
import hubitat.zwave.commands.associationv2.AssociationGroupingsReport;
import hubitat.zwave.commands.associationv2.AssociationRemove;
import hubitat.zwave.commands.associationv2.AssociationReport;
import hubitat.zwave.commands.associationv2.AssociationSet;
import hubitat.zwave.commands.associationv2.AssociationSpecificGroupGet;
import hubitat.zwave.commands.associationv2.AssociationSpecificGroupReport;

import java.util.Map;

/** zwave.associationV2: the commands of Z-Wave command class associationv2, eg: zwave.associationV2.associationGet() */
public abstract class AssociationV2 {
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

    public abstract AssociationSpecificGroupGet associationSpecificGroupGet();

    public abstract AssociationSpecificGroupGet associationSpecificGroupGet(Map<String, Object> properties);

    public abstract AssociationSpecificGroupReport associationSpecificGroupReport();

    public abstract AssociationSpecificGroupReport associationSpecificGroupReport(Map<String, Object> properties);
}
