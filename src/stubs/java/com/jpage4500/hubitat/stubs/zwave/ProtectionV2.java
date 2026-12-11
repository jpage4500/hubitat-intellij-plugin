package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.protectionv2.ProtectionEcGet;
import hubitat.zwave.commands.protectionv2.ProtectionEcReport;
import hubitat.zwave.commands.protectionv2.ProtectionEcSet;
import hubitat.zwave.commands.protectionv2.ProtectionGet;
import hubitat.zwave.commands.protectionv2.ProtectionReport;
import hubitat.zwave.commands.protectionv2.ProtectionSet;
import hubitat.zwave.commands.protectionv2.ProtectionSupportedGet;
import hubitat.zwave.commands.protectionv2.ProtectionSupportedReport;
import hubitat.zwave.commands.protectionv2.ProtectionTimeoutGet;
import hubitat.zwave.commands.protectionv2.ProtectionTimeoutReport;
import hubitat.zwave.commands.protectionv2.ProtectionTimeoutSet;

import java.util.Map;

/** zwave.protectionV2: the commands of Z-Wave command class protectionv2, eg: zwave.protectionV2.protectionEcGet() */
public abstract class ProtectionV2 {
    public abstract ProtectionEcGet protectionEcGet();

    public abstract ProtectionEcGet protectionEcGet(Map<String, Object> properties);

    public abstract ProtectionEcReport protectionEcReport();

    public abstract ProtectionEcReport protectionEcReport(Map<String, Object> properties);

    public abstract ProtectionEcSet protectionEcSet();

    public abstract ProtectionEcSet protectionEcSet(Map<String, Object> properties);

    public abstract ProtectionGet protectionGet();

    public abstract ProtectionGet protectionGet(Map<String, Object> properties);

    public abstract ProtectionReport protectionReport();

    public abstract ProtectionReport protectionReport(Map<String, Object> properties);

    public abstract ProtectionSet protectionSet();

    public abstract ProtectionSet protectionSet(Map<String, Object> properties);

    public abstract ProtectionSupportedGet protectionSupportedGet();

    public abstract ProtectionSupportedGet protectionSupportedGet(Map<String, Object> properties);

    public abstract ProtectionSupportedReport protectionSupportedReport();

    public abstract ProtectionSupportedReport protectionSupportedReport(Map<String, Object> properties);

    public abstract ProtectionTimeoutGet protectionTimeoutGet();

    public abstract ProtectionTimeoutGet protectionTimeoutGet(Map<String, Object> properties);

    public abstract ProtectionTimeoutReport protectionTimeoutReport();

    public abstract ProtectionTimeoutReport protectionTimeoutReport(Map<String, Object> properties);

    public abstract ProtectionTimeoutSet protectionTimeoutSet();

    public abstract ProtectionTimeoutSet protectionTimeoutSet(Map<String, Object> properties);
}
