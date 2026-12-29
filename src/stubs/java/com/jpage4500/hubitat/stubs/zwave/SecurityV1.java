package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.securityv1.NetworkKeySet;
import hubitat.zwave.commands.securityv1.NetworkKeyVerify;
import hubitat.zwave.commands.securityv1.SecurityCommandsSupportedGet;
import hubitat.zwave.commands.securityv1.SecurityCommandsSupportedReport;
import hubitat.zwave.commands.securityv1.SecurityMessageEncapsulation;
import hubitat.zwave.commands.securityv1.SecurityMessageEncapsulationNonceGet;
import hubitat.zwave.commands.securityv1.SecurityNonceGet;
import hubitat.zwave.commands.securityv1.SecurityNonceReport;
import hubitat.zwave.commands.securityv1.SecuritySchemeGet;
import hubitat.zwave.commands.securityv1.SecuritySchemeInherit;
import hubitat.zwave.commands.securityv1.SecuritySchemeReport;

import java.util.Map;

/** zwave.securityV1: the commands of Z-Wave command class securityv1, eg: zwave.securityV1.networkKeySet() */
public abstract class SecurityV1 {
    public abstract NetworkKeySet networkKeySet();

    public abstract NetworkKeySet networkKeySet(Map<String, Object> properties);

    public abstract NetworkKeyVerify networkKeyVerify();

    public abstract NetworkKeyVerify networkKeyVerify(Map<String, Object> properties);

    public abstract SecurityCommandsSupportedGet securityCommandsSupportedGet();

    public abstract SecurityCommandsSupportedGet securityCommandsSupportedGet(Map<String, Object> properties);

    public abstract SecurityCommandsSupportedReport securityCommandsSupportedReport();

    public abstract SecurityCommandsSupportedReport securityCommandsSupportedReport(Map<String, Object> properties);

    public abstract SecurityMessageEncapsulation securityMessageEncapsulation();

    public abstract SecurityMessageEncapsulation securityMessageEncapsulation(Map<String, Object> properties);

    public abstract SecurityMessageEncapsulationNonceGet securityMessageEncapsulationNonceGet();

    public abstract SecurityMessageEncapsulationNonceGet securityMessageEncapsulationNonceGet(Map<String, Object> properties);

    public abstract SecurityNonceGet securityNonceGet();

    public abstract SecurityNonceGet securityNonceGet(Map<String, Object> properties);

    public abstract SecurityNonceReport securityNonceReport();

    public abstract SecurityNonceReport securityNonceReport(Map<String, Object> properties);

    public abstract SecuritySchemeGet securitySchemeGet();

    public abstract SecuritySchemeGet securitySchemeGet(Map<String, Object> properties);

    public abstract SecuritySchemeInherit securitySchemeInherit();

    public abstract SecuritySchemeInherit securitySchemeInherit(Map<String, Object> properties);

    public abstract SecuritySchemeReport securitySchemeReport();

    public abstract SecuritySchemeReport securitySchemeReport(Map<String, Object> properties);
}
