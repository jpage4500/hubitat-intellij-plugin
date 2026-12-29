package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.hrvcontrolv1.HrvControlBypassGet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlBypassReport;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlBypassSet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlModeGet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlModeReport;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlModeSet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlModeSupportedGet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlModeSupportedReport;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlVentilationRateGet;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlVentilationRateReport;
import hubitat.zwave.commands.hrvcontrolv1.HrvControlVentilationRateSet;

import java.util.Map;

/** zwave.hrvControlV1: the commands of Z-Wave command class hrvcontrolv1, eg: zwave.hrvControlV1.hrvControlBypassGet() */
public abstract class HrvControlV1 {
    public abstract HrvControlBypassGet hrvControlBypassGet();

    public abstract HrvControlBypassGet hrvControlBypassGet(Map<String, Object> properties);

    public abstract HrvControlBypassReport hrvControlBypassReport();

    public abstract HrvControlBypassReport hrvControlBypassReport(Map<String, Object> properties);

    public abstract HrvControlBypassSet hrvControlBypassSet();

    public abstract HrvControlBypassSet hrvControlBypassSet(Map<String, Object> properties);

    public abstract HrvControlModeGet hrvControlModeGet();

    public abstract HrvControlModeGet hrvControlModeGet(Map<String, Object> properties);

    public abstract HrvControlModeReport hrvControlModeReport();

    public abstract HrvControlModeReport hrvControlModeReport(Map<String, Object> properties);

    public abstract HrvControlModeSet hrvControlModeSet();

    public abstract HrvControlModeSet hrvControlModeSet(Map<String, Object> properties);

    public abstract HrvControlModeSupportedGet hrvControlModeSupportedGet();

    public abstract HrvControlModeSupportedGet hrvControlModeSupportedGet(Map<String, Object> properties);

    public abstract HrvControlModeSupportedReport hrvControlModeSupportedReport();

    public abstract HrvControlModeSupportedReport hrvControlModeSupportedReport(Map<String, Object> properties);

    public abstract HrvControlVentilationRateGet hrvControlVentilationRateGet();

    public abstract HrvControlVentilationRateGet hrvControlVentilationRateGet(Map<String, Object> properties);

    public abstract HrvControlVentilationRateReport hrvControlVentilationRateReport();

    public abstract HrvControlVentilationRateReport hrvControlVentilationRateReport(Map<String, Object> properties);

    public abstract HrvControlVentilationRateSet hrvControlVentilationRateSet();

    public abstract HrvControlVentilationRateSet hrvControlVentilationRateSet(Map<String, Object> properties);
}
