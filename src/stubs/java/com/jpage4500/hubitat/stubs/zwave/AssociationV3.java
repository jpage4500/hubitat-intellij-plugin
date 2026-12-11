package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationv3.AssociationGet;
import hubitat.zwave.commands.associationv3.AssociationGroupingsGet;
import hubitat.zwave.commands.associationv3.AssociationGroupingsReport;
import hubitat.zwave.commands.associationv3.AssociationRemove;
import hubitat.zwave.commands.associationv3.AssociationReport;
import hubitat.zwave.commands.associationv3.AssociationSet;
import hubitat.zwave.commands.associationv3.AssociationSpecificGroupGet;
import hubitat.zwave.commands.associationv3.AssociationSpecificGroupReport;

import java.util.Map;

/** zwave.associationV3: the commands of Z-Wave command class associationv3, eg: zwave.associationV3.associationGet() */
public abstract class AssociationV3 {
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
