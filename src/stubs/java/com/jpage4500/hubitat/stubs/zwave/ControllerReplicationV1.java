package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.controllerreplicationv1.CtrlReplicationTransferGroup;
import hubitat.zwave.commands.controllerreplicationv1.CtrlReplicationTransferGroupName;
import hubitat.zwave.commands.controllerreplicationv1.CtrlReplicationTransferScene;
import hubitat.zwave.commands.controllerreplicationv1.CtrlReplicationTransferSceneName;

import java.util.Map;

/** zwave.controllerReplicationV1: the commands of Z-Wave command class controllerreplicationv1, eg: zwave.controllerReplicationV1.ctrlReplicationTransferGroup() */
public abstract class ControllerReplicationV1 {
    public abstract CtrlReplicationTransferGroup ctrlReplicationTransferGroup();

    public abstract CtrlReplicationTransferGroup ctrlReplicationTransferGroup(Map<String, Object> properties);

    public abstract CtrlReplicationTransferGroupName ctrlReplicationTransferGroupName();

    public abstract CtrlReplicationTransferGroupName ctrlReplicationTransferGroupName(Map<String, Object> properties);

    public abstract CtrlReplicationTransferScene ctrlReplicationTransferScene();

    public abstract CtrlReplicationTransferScene ctrlReplicationTransferScene(Map<String, Object> properties);

    public abstract CtrlReplicationTransferSceneName ctrlReplicationTransferSceneName();

    public abstract CtrlReplicationTransferSceneName ctrlReplicationTransferSceneName(Map<String, Object> properties);
}
