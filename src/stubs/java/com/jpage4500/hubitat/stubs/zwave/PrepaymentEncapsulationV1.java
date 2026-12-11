package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.prepaymentencapsulationv1.CmdEncapsulation;

import java.util.Map;

/** zwave.prepaymentEncapsulationV1: the commands of Z-Wave command class prepaymentencapsulationv1, eg: zwave.prepaymentEncapsulationV1.cmdEncapsulation() */
public abstract class PrepaymentEncapsulationV1 {
    public abstract CmdEncapsulation cmdEncapsulation();

    public abstract CmdEncapsulation cmdEncapsulation(Map<String, Object> properties);
}
