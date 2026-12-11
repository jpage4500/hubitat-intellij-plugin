package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.simpleavcontrolv1.SimpleAvControlGet;
import hubitat.zwave.commands.simpleavcontrolv1.SimpleAvControlReport;
import hubitat.zwave.commands.simpleavcontrolv1.SimpleAvControlSet;
import hubitat.zwave.commands.simpleavcontrolv1.SimpleAvControlSupportedGet;
import hubitat.zwave.commands.simpleavcontrolv1.SimpleAvControlSupportedReport;

import java.util.Map;

/** zwave.simpleAvControlV1: the commands of Z-Wave command class simpleavcontrolv1, eg: zwave.simpleAvControlV1.simpleAvControlGet() */
public abstract class SimpleAvControlV1 {
    public abstract SimpleAvControlGet simpleAvControlGet();

    public abstract SimpleAvControlGet simpleAvControlGet(Map<String, Object> properties);

    public abstract SimpleAvControlReport simpleAvControlReport();

    public abstract SimpleAvControlReport simpleAvControlReport(Map<String, Object> properties);

    public abstract SimpleAvControlSet simpleAvControlSet();

    public abstract SimpleAvControlSet simpleAvControlSet(Map<String, Object> properties);

    public abstract SimpleAvControlSupportedGet simpleAvControlSupportedGet();

    public abstract SimpleAvControlSupportedGet simpleAvControlSupportedGet(Map<String, Object> properties);

    public abstract SimpleAvControlSupportedReport simpleAvControlSupportedReport();

    public abstract SimpleAvControlSupportedReport simpleAvControlSupportedReport(Map<String, Object> properties);
}
