package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.applicationstatusv1.ApplicationBusy;
import hubitat.zwave.commands.applicationstatusv1.ApplicationRejectedRequest;

import java.util.Map;

/** zwave.applicationStatusV1: the commands of Z-Wave command class applicationstatusv1, eg: zwave.applicationStatusV1.applicationBusy() */
public abstract class ApplicationStatusV1 {
    public abstract ApplicationBusy applicationBusy();

    public abstract ApplicationBusy applicationBusy(Map<String, Object> properties);

    public abstract ApplicationRejectedRequest applicationRejectedRequest();

    public abstract ApplicationRejectedRequest applicationRejectedRequest(Map<String, Object> properties);
}
