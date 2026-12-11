package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.energyproductionv1.EnergyProductionGet;
import hubitat.zwave.commands.energyproductionv1.EnergyProductionReport;

import java.util.Map;

/** zwave.energyProductionV1: the commands of Z-Wave command class energyproductionv1, eg: zwave.energyProductionV1.energyProductionGet() */
public abstract class EnergyProductionV1 {
    public abstract EnergyProductionGet energyProductionGet();

    public abstract EnergyProductionGet energyProductionGet(Map<String, Object> properties);

    public abstract EnergyProductionReport energyProductionReport();

    public abstract EnergyProductionReport energyProductionReport(Map<String, Object> properties);
}
