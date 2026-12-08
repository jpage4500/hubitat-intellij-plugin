package com.hubitat.hub.domain;

import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/** The hub's location: mode, time zone, sunrise/sunset. Available as {@code location}. */
public interface Location {
    Long getId();

    String getName();

    /** current mode name, eg: "Day" */
    String getMode();

    void setMode(String mode);

    List<Object> getModes();

    /** Hubitat Safety Monitor status, eg: "armedAway", "disarmed" */
    String getHsmStatus();

    TimeZone getTimeZone();

    String getTemperatureScale();

    String getZipCode();

    java.math.BigDecimal getLatitude();

    java.math.BigDecimal getLongitude();

    Date getSunrise();

    Date getSunset();
}
