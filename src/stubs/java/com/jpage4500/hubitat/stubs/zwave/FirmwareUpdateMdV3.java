package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareMdGet;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareMdReport;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareUpdateMdGet;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareUpdateMdReport;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareUpdateMdRequestGet;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareUpdateMdRequestReport;
import hubitat.zwave.commands.firmwareupdatemdv3.FirmwareUpdateMdStatusReport;

import java.util.Map;

/** zwave.firmwareUpdateMdV3: the commands of Z-Wave command class firmwareupdatemdv3, eg: zwave.firmwareUpdateMdV3.firmwareMdGet() */
public abstract class FirmwareUpdateMdV3 {
    public abstract FirmwareMdGet firmwareMdGet();

    public abstract FirmwareMdGet firmwareMdGet(Map<String, Object> properties);

    public abstract FirmwareMdReport firmwareMdReport();

    public abstract FirmwareMdReport firmwareMdReport(Map<String, Object> properties);

    public abstract FirmwareUpdateMdGet firmwareUpdateMdGet();

    public abstract FirmwareUpdateMdGet firmwareUpdateMdGet(Map<String, Object> properties);

    public abstract FirmwareUpdateMdReport firmwareUpdateMdReport();

    public abstract FirmwareUpdateMdReport firmwareUpdateMdReport(Map<String, Object> properties);

    public abstract FirmwareUpdateMdRequestGet firmwareUpdateMdRequestGet();

    public abstract FirmwareUpdateMdRequestGet firmwareUpdateMdRequestGet(Map<String, Object> properties);

    public abstract FirmwareUpdateMdRequestReport firmwareUpdateMdRequestReport();

    public abstract FirmwareUpdateMdRequestReport firmwareUpdateMdRequestReport(Map<String, Object> properties);

    public abstract FirmwareUpdateMdStatusReport firmwareUpdateMdStatusReport();

    public abstract FirmwareUpdateMdStatusReport firmwareUpdateMdStatusReport(Map<String, Object> properties);
}
