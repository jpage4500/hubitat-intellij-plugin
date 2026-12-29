package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.ratetblmonitorv1.RateTblActiveRateGet;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblActiveRateReport;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblCurrentDataGet;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblCurrentDataReport;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblGet;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblHistoricalDataGet;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblHistoricalDataReport;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblReport;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblSupportedGet;
import hubitat.zwave.commands.ratetblmonitorv1.RateTblSupportedReport;

import java.util.Map;

/** zwave.rateTblMonitorV1: the commands of Z-Wave command class ratetblmonitorv1, eg: zwave.rateTblMonitorV1.rateTblActiveRateGet() */
public abstract class RateTblMonitorV1 {
    public abstract RateTblActiveRateGet rateTblActiveRateGet();

    public abstract RateTblActiveRateGet rateTblActiveRateGet(Map<String, Object> properties);

    public abstract RateTblActiveRateReport rateTblActiveRateReport();

    public abstract RateTblActiveRateReport rateTblActiveRateReport(Map<String, Object> properties);

    public abstract RateTblCurrentDataGet rateTblCurrentDataGet();

    public abstract RateTblCurrentDataGet rateTblCurrentDataGet(Map<String, Object> properties);

    public abstract RateTblCurrentDataReport rateTblCurrentDataReport();

    public abstract RateTblCurrentDataReport rateTblCurrentDataReport(Map<String, Object> properties);

    public abstract RateTblGet rateTblGet();

    public abstract RateTblGet rateTblGet(Map<String, Object> properties);

    public abstract RateTblHistoricalDataGet rateTblHistoricalDataGet();

    public abstract RateTblHistoricalDataGet rateTblHistoricalDataGet(Map<String, Object> properties);

    public abstract RateTblHistoricalDataReport rateTblHistoricalDataReport();

    public abstract RateTblHistoricalDataReport rateTblHistoricalDataReport(Map<String, Object> properties);

    public abstract RateTblReport rateTblReport();

    public abstract RateTblReport rateTblReport(Map<String, Object> properties);

    public abstract RateTblSupportedGet rateTblSupportedGet();

    public abstract RateTblSupportedGet rateTblSupportedGet(Map<String, Object> properties);

    public abstract RateTblSupportedReport rateTblSupportedReport();

    public abstract RateTblSupportedReport rateTblSupportedReport(Map<String, Object> properties);
}
