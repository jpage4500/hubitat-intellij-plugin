package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblCostGet;
import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblCostReport;
import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblGet;
import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblReport;
import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblSupplierGet;
import hubitat.zwave.commands.tarifftblmonitorv1.TariffTblSupplierReport;

import java.util.Map;

/** zwave.tariffTblMonitorV1: the commands of Z-Wave command class tarifftblmonitorv1, eg: zwave.tariffTblMonitorV1.tariffTblCostGet() */
public abstract class TariffTblMonitorV1 {
    public abstract TariffTblCostGet tariffTblCostGet();

    public abstract TariffTblCostGet tariffTblCostGet(Map<String, Object> properties);

    public abstract TariffTblCostReport tariffTblCostReport();

    public abstract TariffTblCostReport tariffTblCostReport(Map<String, Object> properties);

    public abstract TariffTblGet tariffTblGet();

    public abstract TariffTblGet tariffTblGet(Map<String, Object> properties);

    public abstract TariffTblReport tariffTblReport();

    public abstract TariffTblReport tariffTblReport(Map<String, Object> properties);

    public abstract TariffTblSupplierGet tariffTblSupplierGet();

    public abstract TariffTblSupplierGet tariffTblSupplierGet(Map<String, Object> properties);

    public abstract TariffTblSupplierReport tariffTblSupplierReport();

    public abstract TariffTblSupplierReport tariffTblSupplierReport(Map<String, Object> properties);
}
