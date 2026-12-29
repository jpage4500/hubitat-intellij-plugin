package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.screenattributesv2.ScreenAttributesGet;
import hubitat.zwave.commands.screenattributesv2.ScreenAttributesReport;

import java.util.Map;

/** zwave.screenAttributesV2: the commands of Z-Wave command class screenattributesv2, eg: zwave.screenAttributesV2.screenAttributesGet() */
public abstract class ScreenAttributesV2 {
    public abstract ScreenAttributesGet screenAttributesGet();

    public abstract ScreenAttributesGet screenAttributesGet(Map<String, Object> properties);

    public abstract ScreenAttributesReport screenAttributesReport();

    public abstract ScreenAttributesReport screenAttributesReport(Map<String, Object> properties);
}
