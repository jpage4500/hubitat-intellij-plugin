package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.protectionv1.ProtectionGet;
import hubitat.zwave.commands.protectionv1.ProtectionReport;
import hubitat.zwave.commands.protectionv1.ProtectionSet;

import java.util.Map;

/** zwave.protectionV1: the commands of Z-Wave command class protectionv1, eg: zwave.protectionV1.protectionGet() */
public abstract class ProtectionV1 {
    public abstract ProtectionGet protectionGet();

    public abstract ProtectionGet protectionGet(Map<String, Object> properties);

    public abstract ProtectionReport protectionReport();

    public abstract ProtectionReport protectionReport(Map<String, Object> properties);

    public abstract ProtectionSet protectionSet();

    public abstract ProtectionSet protectionSet(Map<String, Object> properties);
}
