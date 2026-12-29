package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.hrvstatusv1.HrvStatusGet;
import hubitat.zwave.commands.hrvstatusv1.HrvStatusReport;
import hubitat.zwave.commands.hrvstatusv1.HrvStatusSupportedGet;
import hubitat.zwave.commands.hrvstatusv1.HrvStatusSupportedReport;

import java.util.Map;

/** zwave.hrvStatusV1: the commands of Z-Wave command class hrvstatusv1, eg: zwave.hrvStatusV1.hrvStatusGet() */
public abstract class HrvStatusV1 {
    public abstract HrvStatusGet hrvStatusGet();

    public abstract HrvStatusGet hrvStatusGet(Map<String, Object> properties);

    public abstract HrvStatusReport hrvStatusReport();

    public abstract HrvStatusReport hrvStatusReport(Map<String, Object> properties);

    public abstract HrvStatusSupportedGet hrvStatusSupportedGet();

    public abstract HrvStatusSupportedGet hrvStatusSupportedGet(Map<String, Object> properties);

    public abstract HrvStatusSupportedReport hrvStatusSupportedReport();

    public abstract HrvStatusSupportedReport hrvStatusSupportedReport(Map<String, Object> properties);
}
