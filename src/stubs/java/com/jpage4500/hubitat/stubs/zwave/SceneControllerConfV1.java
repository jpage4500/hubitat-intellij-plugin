package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.scenecontrollerconfv1.SceneControllerConfGet;
import hubitat.zwave.commands.scenecontrollerconfv1.SceneControllerConfReport;
import hubitat.zwave.commands.scenecontrollerconfv1.SceneControllerConfSet;

import java.util.Map;

/** zwave.sceneControllerConfV1: the commands of Z-Wave command class scenecontrollerconfv1, eg: zwave.sceneControllerConfV1.sceneControllerConfGet() */
public abstract class SceneControllerConfV1 {
    public abstract SceneControllerConfGet sceneControllerConfGet();

    public abstract SceneControllerConfGet sceneControllerConfGet(Map<String, Object> properties);

    public abstract SceneControllerConfReport sceneControllerConfReport();

    public abstract SceneControllerConfReport sceneControllerConfReport(Map<String, Object> properties);

    public abstract SceneControllerConfSet sceneControllerConfSet();

    public abstract SceneControllerConfSet sceneControllerConfSet(Map<String, Object> properties);
}
