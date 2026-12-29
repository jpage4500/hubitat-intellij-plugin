package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.groupingnamev1.GroupingNameGet;
import hubitat.zwave.commands.groupingnamev1.GroupingNameReport;
import hubitat.zwave.commands.groupingnamev1.GroupingNameSet;

import java.util.Map;

/** zwave.groupingNameV1: the commands of Z-Wave command class groupingnamev1, eg: zwave.groupingNameV1.groupingNameGet() */
public abstract class GroupingNameV1 {
    public abstract GroupingNameGet groupingNameGet();

    public abstract GroupingNameGet groupingNameGet(Map<String, Object> properties);

    public abstract GroupingNameReport groupingNameReport();

    public abstract GroupingNameReport groupingNameReport(Map<String, Object> properties);

    public abstract GroupingNameSet groupingNameSet();

    public abstract GroupingNameSet groupingNameSet(Map<String, Object> properties);
}
