package com.hubitat.hub.domain;

import com.hubitat.app.DeviceWrapper;

import java.util.Date;

/** An event passed to a subscribe() handler. */
public interface Event {
    String getName();

    String getValue();

    String getDisplayName();

    String getDescriptionText();

    String getUnit();

    String getSource();

    Date getDate();

    Long getDeviceId();

    DeviceWrapper getDevice();

    Integer getIntegerValue();

    Double getDoubleValue();

    Float getFloatValue();

    Number getNumberValue();

    boolean isStateChange();
}
