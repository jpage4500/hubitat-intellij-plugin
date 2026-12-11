package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.soundswitchv1.ConfigurationGet;
import hubitat.zwave.commands.soundswitchv1.ConfigurationReport;
import hubitat.zwave.commands.soundswitchv1.ConfigurationSet;
import hubitat.zwave.commands.soundswitchv1.ToneInfoGet;
import hubitat.zwave.commands.soundswitchv1.ToneInfoReport;
import hubitat.zwave.commands.soundswitchv1.TonePlayGet;
import hubitat.zwave.commands.soundswitchv1.TonePlayReport;
import hubitat.zwave.commands.soundswitchv1.TonePlaySet;
import hubitat.zwave.commands.soundswitchv1.TonesNumberGet;
import hubitat.zwave.commands.soundswitchv1.TonesNumberReport;

import java.util.Map;

/** zwave.soundSwitchV1: the commands of Z-Wave command class soundswitchv1, eg: zwave.soundSwitchV1.configurationGet() */
public abstract class SoundSwitchV1 {
    public abstract ConfigurationGet configurationGet();

    public abstract ConfigurationGet configurationGet(Map<String, Object> properties);

    public abstract ConfigurationReport configurationReport();

    public abstract ConfigurationReport configurationReport(Map<String, Object> properties);

    public abstract ConfigurationSet configurationSet();

    public abstract ConfigurationSet configurationSet(Map<String, Object> properties);

    public abstract ToneInfoGet toneInfoGet();

    public abstract ToneInfoGet toneInfoGet(Map<String, Object> properties);

    public abstract ToneInfoReport toneInfoReport();

    public abstract ToneInfoReport toneInfoReport(Map<String, Object> properties);

    public abstract TonePlayGet tonePlayGet();

    public abstract TonePlayGet tonePlayGet(Map<String, Object> properties);

    public abstract TonePlayReport tonePlayReport();

    public abstract TonePlayReport tonePlayReport(Map<String, Object> properties);

    public abstract TonePlaySet tonePlaySet();

    public abstract TonePlaySet tonePlaySet(Map<String, Object> properties);

    public abstract TonesNumberGet tonesNumberGet();

    public abstract TonesNumberGet tonesNumberGet(Map<String, Object> properties);

    public abstract TonesNumberReport tonesNumberReport();

    public abstract TonesNumberReport tonesNumberReport(Map<String, Object> properties);
}
