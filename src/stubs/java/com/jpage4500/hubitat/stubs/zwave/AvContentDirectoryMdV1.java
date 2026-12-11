package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdByLetterGet;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdByLetterReport;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdChildCountGet;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdChildCountReport;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdGet;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvContentBrowseMdReport;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvMatchItemToRendererMdGet;
import hubitat.zwave.commands.avcontentdirectorymdv1.AvMatchItemToRendererMdReport;

import java.util.Map;

/** zwave.avContentDirectoryMdV1: the commands of Z-Wave command class avcontentdirectorymdv1, eg: zwave.avContentDirectoryMdV1.avContentBrowseMdByLetterGet() */
public abstract class AvContentDirectoryMdV1 {
    public abstract AvContentBrowseMdByLetterGet avContentBrowseMdByLetterGet();

    public abstract AvContentBrowseMdByLetterGet avContentBrowseMdByLetterGet(Map<String, Object> properties);

    public abstract AvContentBrowseMdByLetterReport avContentBrowseMdByLetterReport();

    public abstract AvContentBrowseMdByLetterReport avContentBrowseMdByLetterReport(Map<String, Object> properties);

    public abstract AvContentBrowseMdChildCountGet avContentBrowseMdChildCountGet();

    public abstract AvContentBrowseMdChildCountGet avContentBrowseMdChildCountGet(Map<String, Object> properties);

    public abstract AvContentBrowseMdChildCountReport avContentBrowseMdChildCountReport();

    public abstract AvContentBrowseMdChildCountReport avContentBrowseMdChildCountReport(Map<String, Object> properties);

    public abstract AvContentBrowseMdGet avContentBrowseMdGet();

    public abstract AvContentBrowseMdGet avContentBrowseMdGet(Map<String, Object> properties);

    public abstract AvContentBrowseMdReport avContentBrowseMdReport();

    public abstract AvContentBrowseMdReport avContentBrowseMdReport(Map<String, Object> properties);

    public abstract AvMatchItemToRendererMdGet avMatchItemToRendererMdGet();

    public abstract AvMatchItemToRendererMdGet avMatchItemToRendererMdGet(Map<String, Object> properties);

    public abstract AvMatchItemToRendererMdReport avMatchItemToRendererMdReport();

    public abstract AvMatchItemToRendererMdReport avMatchItemToRendererMdReport(Map<String, Object> properties);
}
