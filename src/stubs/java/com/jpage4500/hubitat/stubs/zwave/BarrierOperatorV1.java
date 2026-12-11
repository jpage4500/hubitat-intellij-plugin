package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.barrieroperatorv1.BarrierOperatorGet;
import hubitat.zwave.commands.barrieroperatorv1.BarrierOperatorReport;
import hubitat.zwave.commands.barrieroperatorv1.BarrierOperatorSet;

import java.util.Map;

/** zwave.barrierOperatorV1: the commands of Z-Wave command class barrieroperatorv1, eg: zwave.barrierOperatorV1.barrierOperatorGet() */
public abstract class BarrierOperatorV1 {
    public abstract BarrierOperatorGet barrierOperatorGet();

    public abstract BarrierOperatorGet barrierOperatorGet(Map<String, Object> properties);

    public abstract BarrierOperatorReport barrierOperatorReport();

    public abstract BarrierOperatorReport barrierOperatorReport(Map<String, Object> properties);

    public abstract BarrierOperatorSet barrierOperatorSet();

    public abstract BarrierOperatorSet barrierOperatorSet(Map<String, Object> properties);
}
