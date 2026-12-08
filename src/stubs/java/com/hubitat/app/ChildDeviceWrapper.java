package com.hubitat.app;

/** A child device, from addChildDevice() / getChildDevices(). */
public interface ChildDeviceWrapper extends DeviceWrapper {
    Long getParentDeviceId();

    Long getParentAppId();
}
