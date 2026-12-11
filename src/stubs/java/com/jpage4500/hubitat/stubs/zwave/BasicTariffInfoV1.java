package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.basictariffinfov1.BasicTariffInfoGet;
import hubitat.zwave.commands.basictariffinfov1.BasicTariffInfoReport;

import java.util.Map;

/** zwave.basicTariffInfoV1: the commands of Z-Wave command class basictariffinfov1, eg: zwave.basicTariffInfoV1.basicTariffInfoGet() */
public abstract class BasicTariffInfoV1 {
    public abstract BasicTariffInfoGet basicTariffInfoGet();

    public abstract BasicTariffInfoGet basicTariffInfoGet(Map<String, Object> properties);

    public abstract BasicTariffInfoReport basicTariffInfoReport();

    public abstract BasicTariffInfoReport basicTariffInfoReport(Map<String, Object> properties);
}
