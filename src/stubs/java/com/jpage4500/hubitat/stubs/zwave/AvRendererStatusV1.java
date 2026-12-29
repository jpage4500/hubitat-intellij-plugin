package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.avrendererstatusv1.AvRendererStatusGet;
import hubitat.zwave.commands.avrendererstatusv1.AvRendererStatusReport;

import java.util.Map;

/** zwave.avRendererStatusV1: the commands of Z-Wave command class avrendererstatusv1, eg: zwave.avRendererStatusV1.avRendererStatusGet() */
public abstract class AvRendererStatusV1 {
    public abstract AvRendererStatusGet avRendererStatusGet();

    public abstract AvRendererStatusGet avRendererStatusGet(Map<String, Object> properties);

    public abstract AvRendererStatusReport avRendererStatusReport();

    public abstract AvRendererStatusReport avRendererStatusReport(Map<String, Object> properties);
}
