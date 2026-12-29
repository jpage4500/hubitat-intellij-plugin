package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.dcpmonitorv1.DcpEventStatusGet;
import hubitat.zwave.commands.dcpmonitorv1.DcpEventStatusReport;
import hubitat.zwave.commands.dcpmonitorv1.DcpListGet;
import hubitat.zwave.commands.dcpmonitorv1.DcpListReport;

import java.util.Map;

/** zwave.dcpMonitorV1: the commands of Z-Wave command class dcpmonitorv1, eg: zwave.dcpMonitorV1.dcpEventStatusGet() */
public abstract class DcpMonitorV1 {
    public abstract DcpEventStatusGet dcpEventStatusGet();

    public abstract DcpEventStatusGet dcpEventStatusGet(Map<String, Object> properties);

    public abstract DcpEventStatusReport dcpEventStatusReport();

    public abstract DcpEventStatusReport dcpEventStatusReport(Map<String, Object> properties);

    public abstract DcpListGet dcpListGet();

    public abstract DcpListGet dcpListGet(Map<String, Object> properties);

    public abstract DcpListReport dcpListReport();

    public abstract DcpListReport dcpListReport(Map<String, Object> properties);
}
