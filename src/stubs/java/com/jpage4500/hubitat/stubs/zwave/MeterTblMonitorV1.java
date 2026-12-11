package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.metertblmonitorv1.MeterTblCurrentDataGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblCurrentDataReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblHistoricalDataGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblHistoricalDataReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblStatusDateGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblStatusDepthGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblStatusReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblStatusSupportedGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblStatusSupportedReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblTableCapabilityGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblTableIdGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblTableIdReport;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblTablePointAdmNoGet;
import hubitat.zwave.commands.metertblmonitorv1.MeterTblTablePointAdmNoReport;

import java.util.Map;

/** zwave.meterTblMonitorV1: the commands of Z-Wave command class metertblmonitorv1, eg: zwave.meterTblMonitorV1.meterTblCurrentDataGet() */
public abstract class MeterTblMonitorV1 {
    public abstract MeterTblCurrentDataGet meterTblCurrentDataGet();

    public abstract MeterTblCurrentDataGet meterTblCurrentDataGet(Map<String, Object> properties);

    public abstract MeterTblCurrentDataReport meterTblCurrentDataReport();

    public abstract MeterTblCurrentDataReport meterTblCurrentDataReport(Map<String, Object> properties);

    public abstract MeterTblHistoricalDataGet meterTblHistoricalDataGet();

    public abstract MeterTblHistoricalDataGet meterTblHistoricalDataGet(Map<String, Object> properties);

    public abstract MeterTblHistoricalDataReport meterTblHistoricalDataReport();

    public abstract MeterTblHistoricalDataReport meterTblHistoricalDataReport(Map<String, Object> properties);

    public abstract MeterTblReport meterTblReport();

    public abstract MeterTblReport meterTblReport(Map<String, Object> properties);

    public abstract MeterTblStatusDateGet meterTblStatusDateGet();

    public abstract MeterTblStatusDateGet meterTblStatusDateGet(Map<String, Object> properties);

    public abstract MeterTblStatusDepthGet meterTblStatusDepthGet();

    public abstract MeterTblStatusDepthGet meterTblStatusDepthGet(Map<String, Object> properties);

    public abstract MeterTblStatusReport meterTblStatusReport();

    public abstract MeterTblStatusReport meterTblStatusReport(Map<String, Object> properties);

    public abstract MeterTblStatusSupportedGet meterTblStatusSupportedGet();

    public abstract MeterTblStatusSupportedGet meterTblStatusSupportedGet(Map<String, Object> properties);

    public abstract MeterTblStatusSupportedReport meterTblStatusSupportedReport();

    public abstract MeterTblStatusSupportedReport meterTblStatusSupportedReport(Map<String, Object> properties);

    public abstract MeterTblTableCapabilityGet meterTblTableCapabilityGet();

    public abstract MeterTblTableCapabilityGet meterTblTableCapabilityGet(Map<String, Object> properties);

    public abstract MeterTblTableIdGet meterTblTableIdGet();

    public abstract MeterTblTableIdGet meterTblTableIdGet(Map<String, Object> properties);

    public abstract MeterTblTableIdReport meterTblTableIdReport();

    public abstract MeterTblTableIdReport meterTblTableIdReport(Map<String, Object> properties);

    public abstract MeterTblTablePointAdmNoGet meterTblTablePointAdmNoGet();

    public abstract MeterTblTablePointAdmNoGet meterTblTablePointAdmNoGet(Map<String, Object> properties);

    public abstract MeterTblTablePointAdmNoReport meterTblTablePointAdmNoReport();

    public abstract MeterTblTablePointAdmNoReport meterTblTablePointAdmNoReport(Map<String, Object> properties);
}
