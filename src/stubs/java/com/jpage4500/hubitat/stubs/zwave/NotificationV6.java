package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.notificationv6.EventSupportedGet;
import hubitat.zwave.commands.notificationv6.EventSupportedReport;
import hubitat.zwave.commands.notificationv6.NotificationGet;
import hubitat.zwave.commands.notificationv6.NotificationReport;
import hubitat.zwave.commands.notificationv6.NotificationSet;
import hubitat.zwave.commands.notificationv6.NotificationSupportedGet;
import hubitat.zwave.commands.notificationv6.NotificationSupportedReport;

import java.util.Map;

/** zwave.notificationV6: the commands of Z-Wave command class notificationv6, eg: zwave.notificationV6.eventSupportedGet() */
public abstract class NotificationV6 {
    public abstract EventSupportedGet eventSupportedGet();

    public abstract EventSupportedGet eventSupportedGet(Map<String, Object> properties);

    public abstract EventSupportedReport eventSupportedReport();

    public abstract EventSupportedReport eventSupportedReport(Map<String, Object> properties);

    public abstract NotificationGet notificationGet();

    public abstract NotificationGet notificationGet(Map<String, Object> properties);

    public abstract NotificationReport notificationReport();

    public abstract NotificationReport notificationReport(Map<String, Object> properties);

    public abstract NotificationSet notificationSet();

    public abstract NotificationSet notificationSet(Map<String, Object> properties);

    public abstract NotificationSupportedGet notificationSupportedGet();

    public abstract NotificationSupportedGet notificationSupportedGet(Map<String, Object> properties);

    public abstract NotificationSupportedReport notificationSupportedReport();

    public abstract NotificationSupportedReport notificationSupportedReport(Map<String, Object> properties);
}
