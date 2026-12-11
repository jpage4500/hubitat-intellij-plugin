package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.prepaymentv1.PrepaymentBalanceGet;
import hubitat.zwave.commands.prepaymentv1.PrepaymentBalanceReport;
import hubitat.zwave.commands.prepaymentv1.PrepaymentSupportedGet;
import hubitat.zwave.commands.prepaymentv1.PrepaymentSupportedReport;

import java.util.Map;

/** zwave.prepaymentV1: the commands of Z-Wave command class prepaymentv1, eg: zwave.prepaymentV1.prepaymentBalanceGet() */
public abstract class PrepaymentV1 {
    public abstract PrepaymentBalanceGet prepaymentBalanceGet();

    public abstract PrepaymentBalanceGet prepaymentBalanceGet(Map<String, Object> properties);

    public abstract PrepaymentBalanceReport prepaymentBalanceReport();

    public abstract PrepaymentBalanceReport prepaymentBalanceReport(Map<String, Object> properties);

    public abstract PrepaymentSupportedGet prepaymentSupportedGet();

    public abstract PrepaymentSupportedGet prepaymentSupportedGet(Map<String, Object> properties);

    public abstract PrepaymentSupportedReport prepaymentSupportedReport();

    public abstract PrepaymentSupportedReport prepaymentSupportedReport(Map<String, Object> properties);
}
