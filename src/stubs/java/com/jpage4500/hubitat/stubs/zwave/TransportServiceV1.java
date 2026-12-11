package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.transportservicev1.CommandFirstFragment;
import hubitat.zwave.commands.transportservicev1.CommandFragmentComplete;
import hubitat.zwave.commands.transportservicev1.CommandFragmentRequest;
import hubitat.zwave.commands.transportservicev1.CommandFragmentWait;
import hubitat.zwave.commands.transportservicev1.CommandSubsequentFragment;

import java.util.Map;

/** zwave.transportServiceV1: the commands of Z-Wave command class transportservicev1, eg: zwave.transportServiceV1.commandFirstFragment() */
public abstract class TransportServiceV1 {
    public abstract CommandFirstFragment commandFirstFragment();

    public abstract CommandFirstFragment commandFirstFragment(Map<String, Object> properties);

    public abstract CommandFragmentComplete commandFragmentComplete();

    public abstract CommandFragmentComplete commandFragmentComplete(Map<String, Object> properties);

    public abstract CommandFragmentRequest commandFragmentRequest();

    public abstract CommandFragmentRequest commandFragmentRequest(Map<String, Object> properties);

    public abstract CommandFragmentWait commandFragmentWait();

    public abstract CommandFragmentWait commandFragmentWait(Map<String, Object> properties);

    public abstract CommandSubsequentFragment commandSubsequentFragment();

    public abstract CommandSubsequentFragment commandSubsequentFragment(Map<String, Object> properties);
}
