package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeLocationGet;
import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeLocationReport;
import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeLocationSet;
import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeNameGet;
import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeNameReport;
import hubitat.zwave.commands.nodenamingv1.NodeNamingNodeNameSet;

import java.util.Map;

/** zwave.nodeNamingV1: the commands of Z-Wave command class nodenamingv1, eg: zwave.nodeNamingV1.nodeNamingNodeLocationGet() */
public abstract class NodeNamingV1 {
    public abstract NodeNamingNodeLocationGet nodeNamingNodeLocationGet();

    public abstract NodeNamingNodeLocationGet nodeNamingNodeLocationGet(Map<String, Object> properties);

    public abstract NodeNamingNodeLocationReport nodeNamingNodeLocationReport();

    public abstract NodeNamingNodeLocationReport nodeNamingNodeLocationReport(Map<String, Object> properties);

    public abstract NodeNamingNodeLocationSet nodeNamingNodeLocationSet();

    public abstract NodeNamingNodeLocationSet nodeNamingNodeLocationSet(Map<String, Object> properties);

    public abstract NodeNamingNodeNameGet nodeNamingNodeNameGet();

    public abstract NodeNamingNodeNameGet nodeNamingNodeNameGet(Map<String, Object> properties);

    public abstract NodeNamingNodeNameReport nodeNamingNodeNameReport();

    public abstract NodeNamingNodeNameReport nodeNamingNodeNameReport(Map<String, Object> properties);

    public abstract NodeNamingNodeNameSet nodeNamingNodeNameSet();

    public abstract NodeNamingNodeNameSet nodeNamingNodeNameSet(Map<String, Object> properties);
}
