package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.remoteassociationactivatev1.RemoteAssociationActivate;

import java.util.Map;

/** zwave.remoteAssociationActivateV1: the commands of Z-Wave command class remoteassociationactivatev1, eg: zwave.remoteAssociationActivateV1.remoteAssociationActivate() */
public abstract class RemoteAssociationActivateV1 {
    public abstract RemoteAssociationActivate remoteAssociationActivate();

    public abstract RemoteAssociationActivate remoteAssociationActivate(Map<String, Object> properties);
}
