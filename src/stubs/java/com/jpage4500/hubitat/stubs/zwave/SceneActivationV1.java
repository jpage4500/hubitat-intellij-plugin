package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sceneactivationv1.SceneActivationSet;

import java.util.Map;

/** zwave.sceneActivationV1: the commands of Z-Wave command class sceneactivationv1, eg: zwave.sceneActivationV1.sceneActivationSet() */
public abstract class SceneActivationV1 {
    public abstract SceneActivationSet sceneActivationSet();

    public abstract SceneActivationSet sceneActivationSet(Map<String, Object> properties);
}
