package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sceneactuatorconfv1.SceneActuatorConfGet;
import hubitat.zwave.commands.sceneactuatorconfv1.SceneActuatorConfReport;
import hubitat.zwave.commands.sceneactuatorconfv1.SceneActuatorConfSet;

import java.util.Map;

/** zwave.sceneActuatorConfV1: the commands of Z-Wave command class sceneactuatorconfv1, eg: zwave.sceneActuatorConfV1.sceneActuatorConfGet() */
public abstract class SceneActuatorConfV1 {
    public abstract SceneActuatorConfGet sceneActuatorConfGet();

    public abstract SceneActuatorConfGet sceneActuatorConfGet(Map<String, Object> properties);

    public abstract SceneActuatorConfReport sceneActuatorConfReport();

    public abstract SceneActuatorConfReport sceneActuatorConfReport(Map<String, Object> properties);

    public abstract SceneActuatorConfSet sceneActuatorConfSet();

    public abstract SceneActuatorConfSet sceneActuatorConfSet(Map<String, Object> properties);
}
