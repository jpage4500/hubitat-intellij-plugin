package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.screenattributesv1.ScreenAttributesGet;
import hubitat.zwave.commands.screenattributesv1.ScreenAttributesReport;

import java.util.Map;

/** zwave.screenAttributesV1: the commands of Z-Wave command class screenattributesv1, eg: zwave.screenAttributesV1.screenAttributesGet() */
public abstract class ScreenAttributesV1 {
    public abstract ScreenAttributesGet screenAttributesGet();

    public abstract ScreenAttributesGet screenAttributesGet(Map<String, Object> properties);

    public abstract ScreenAttributesReport screenAttributesReport();

    public abstract ScreenAttributesReport screenAttributesReport(Map<String, Object> properties);
}
