package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.zwaveplusinfov2.ZwaveplusInfoGet;
import hubitat.zwave.commands.zwaveplusinfov2.ZwaveplusInfoReport;

import java.util.Map;

/** zwave.zwaveplusInfoV2: the commands of Z-Wave command class zwaveplusinfov2, eg: zwave.zwaveplusInfoV2.zwaveplusInfoGet() */
public abstract class ZwaveplusInfoV2 {
    public abstract ZwaveplusInfoGet zwaveplusInfoGet();

    public abstract ZwaveplusInfoGet zwaveplusInfoGet(Map<String, Object> properties);

    public abstract ZwaveplusInfoReport zwaveplusInfoReport();

    public abstract ZwaveplusInfoReport zwaveplusInfoReport(Map<String, Object> properties);
}
