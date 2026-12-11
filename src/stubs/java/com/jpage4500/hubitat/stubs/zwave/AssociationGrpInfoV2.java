package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupCommandListGet;
import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupCommandListReport;
import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupInfoGet;
import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupInfoReport;
import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupNameGet;
import hubitat.zwave.commands.associationgrpinfov2.AssociationGroupNameReport;

import java.util.Map;

/** zwave.associationGrpInfoV2: the commands of Z-Wave command class associationgrpinfov2, eg: zwave.associationGrpInfoV2.associationGroupCommandListGet() */
public abstract class AssociationGrpInfoV2 {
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
