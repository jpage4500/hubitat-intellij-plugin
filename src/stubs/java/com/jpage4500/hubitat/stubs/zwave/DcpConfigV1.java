package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.dcpconfigv1.DcpListRemove;
import hubitat.zwave.commands.dcpconfigv1.DcpListSet;
import hubitat.zwave.commands.dcpconfigv1.DcpListSupportedGet;
import hubitat.zwave.commands.dcpconfigv1.DcpListSupportedReport;

import java.util.Map;

/** zwave.dcpConfigV1: the commands of Z-Wave command class dcpconfigv1, eg: zwave.dcpConfigV1.dcpListRemove() */
public abstract class DcpConfigV1 {
    public abstract DcpListRemove dcpListRemove();

    public abstract DcpListRemove dcpListRemove(Map<String, Object> properties);

    public abstract DcpListSet dcpListSet();

    public abstract DcpListSet dcpListSet(Map<String, Object> properties);

    public abstract DcpListSupportedGet dcpListSupportedGet();

    public abstract DcpListSupportedGet dcpListSupportedGet(Map<String, Object> properties);

    public abstract DcpListSupportedReport dcpListSupportedReport();

    public abstract DcpListSupportedReport dcpListSupportedReport(Map<String, Object> properties);
}
