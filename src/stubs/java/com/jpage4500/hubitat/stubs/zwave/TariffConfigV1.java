package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.tariffconfigv1.TariffTblRemove;
import hubitat.zwave.commands.tariffconfigv1.TariffTblSet;
import hubitat.zwave.commands.tariffconfigv1.TariffTblSupplierSet;

import java.util.Map;

/** zwave.tariffConfigV1: the commands of Z-Wave command class tariffconfigv1, eg: zwave.tariffConfigV1.tariffTblRemove() */
public abstract class TariffConfigV1 {
    public abstract TariffTblRemove tariffTblRemove();

    public abstract TariffTblRemove tariffTblRemove(Map<String, Object> properties);

    public abstract TariffTblSet tariffTblSet();

    public abstract TariffTblSet tariffTblSet(Map<String, Object> properties);

    public abstract TariffTblSupplierSet tariffTblSupplierSet();

    public abstract TariffTblSupplierSet tariffTblSupplierSet(Map<String, Object> properties);
}
