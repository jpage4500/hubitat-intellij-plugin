package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.screenmdv1.ScreenMdGet;
import hubitat.zwave.commands.screenmdv1.ScreenMdReport;

import java.util.Map;

/** zwave.screenMdV1: the commands of Z-Wave command class screenmdv1, eg: zwave.screenMdV1.screenMdGet() */
public abstract class ScreenMdV1 {
    public abstract ScreenMdGet screenMdGet();

    public abstract ScreenMdGet screenMdGet(Map<String, Object> properties);

    public abstract ScreenMdReport screenMdReport();

    public abstract ScreenMdReport screenMdReport(Map<String, Object> properties);
}
