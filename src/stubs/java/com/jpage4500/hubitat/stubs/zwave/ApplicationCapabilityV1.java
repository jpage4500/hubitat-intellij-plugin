package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.applicationcapabilityv1.CommandCommandClassNotSupported;

import java.util.Map;

/** zwave.applicationCapabilityV1: the commands of Z-Wave command class applicationcapabilityv1, eg: zwave.applicationCapabilityV1.commandCommandClassNotSupported() */
public abstract class ApplicationCapabilityV1 {
    public abstract CommandCommandClassNotSupported commandCommandClassNotSupported();

    public abstract CommandCommandClassNotSupported commandCommandClassNotSupported(Map<String, Object> properties);
}
