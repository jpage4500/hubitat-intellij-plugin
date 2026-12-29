package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupCommandListGet;
import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupCommandListReport;
import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupInfoGet;
import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupInfoReport;
import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupNameGet;
import hubitat.zwave.commands.associationgrpinfov1.AssociationGroupNameReport;

import java.util.Map;

/** zwave.associationGrpInfoV1: the commands of Z-Wave command class associationgrpinfov1, eg: zwave.associationGrpInfoV1.associationGroupCommandListGet() */
public abstract class AssociationGrpInfoV1 {
    public abstract AssociationGroupCommandListGet associationGroupCommandListGet();

    public abstract AssociationGroupCommandListGet associationGroupCommandListGet(Map<String, Object> properties);

    public abstract AssociationGroupCommandListReport associationGroupCommandListReport();

    public abstract AssociationGroupCommandListReport associationGroupCommandListReport(Map<String, Object> properties);

    public abstract AssociationGroupInfoGet associationGroupInfoGet();

    public abstract AssociationGroupInfoGet associationGroupInfoGet(Map<String, Object> properties);

    public abstract AssociationGroupInfoReport associationGroupInfoReport();

    public abstract AssociationGroupInfoReport associationGroupInfoReport(Map<String, Object> properties);

    public abstract AssociationGroupNameGet associationGroupNameGet();

    public abstract AssociationGroupNameGet associationGroupNameGet(Map<String, Object> properties);

    public abstract AssociationGroupNameReport associationGroupNameReport();

    public abstract AssociationGroupNameReport associationGroupNameReport(Map<String, Object> properties);
}
