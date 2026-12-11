package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.notificationv7.EventSupportedGet;
import hubitat.zwave.commands.notificationv7.EventSupportedReport;
import hubitat.zwave.commands.notificationv7.NotificationGet;
import hubitat.zwave.commands.notificationv7.NotificationReport;
import hubitat.zwave.commands.notificationv7.NotificationSet;
import hubitat.zwave.commands.notificationv7.NotificationSupportedGet;
import hubitat.zwave.commands.notificationv7.NotificationSupportedReport;

import java.util.Map;

/** zwave.notificationV7: the commands of Z-Wave command class notificationv7, eg: zwave.notificationV7.eventSupportedGet() */
public abstract class NotificationV7 {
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
