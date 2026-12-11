package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multiinstancev1.MultiInstanceCmdEncap;
import hubitat.zwave.commands.multiinstancev1.MultiInstanceGet;
import hubitat.zwave.commands.multiinstancev1.MultiInstanceReport;

import java.util.Map;

/** zwave.multiInstanceV1: the commands of Z-Wave command class multiinstancev1, eg: zwave.multiInstanceV1.multiInstanceCmdEncap() */
public abstract class MultiInstanceV1 {
    public abstract MultiInstanceCmdEncap multiInstanceCmdEncap();

    public abstract MultiInstanceCmdEncap multiInstanceCmdEncap(Map<String, Object> properties);

    public abstract MultiInstanceGet multiInstanceGet();

    public abstract MultiInstanceGet multiInstanceGet(Map<String, Object> properties);

    public abstract MultiInstanceReport multiInstanceReport();

    public abstract MultiInstanceReport multiInstanceReport(Map<String, Object> properties);
}
