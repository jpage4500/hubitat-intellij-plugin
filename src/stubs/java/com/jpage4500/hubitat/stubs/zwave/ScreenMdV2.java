package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.screenmdv2.ScreenMdGet;
import hubitat.zwave.commands.screenmdv2.ScreenMdReport;

import java.util.Map;

/** zwave.screenMdV2: the commands of Z-Wave command class screenmdv2, eg: zwave.screenMdV2.screenMdGet() */
public abstract class ScreenMdV2 {
    public abstract ScreenMdGet screenMdGet();

    public abstract ScreenMdGet screenMdGet(Map<String, Object> properties);

    public abstract ScreenMdReport screenMdReport();

    public abstract ScreenMdReport screenMdReport(Map<String, Object> properties);
}
