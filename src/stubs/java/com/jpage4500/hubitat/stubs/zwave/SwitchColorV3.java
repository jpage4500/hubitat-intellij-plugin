package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchcolorv3.SwitchColorReport;
import hubitat.zwave.commands.switchcolorv3.SwitchColorSet;
import hubitat.zwave.commands.switchcolorv3.SwitchColorStartLevelChange;
import hubitat.zwave.commands.switchcolorv3.SwitchColorStopLevelChange;
import hubitat.zwave.commands.switchcolorv3.SwitchColorSupportedGet;
import hubitat.zwave.commands.switchcolorv3.SwitchColorSupportedReport;

import java.util.Map;

/** zwave.switchColorV3: the commands of Z-Wave command class switchcolorv3, eg: zwave.switchColorV3.switchColorReport() */
public abstract class SwitchColorV3 {
    public abstract SwitchColorReport switchColorReport();

    public abstract SwitchColorReport switchColorReport(Map<String, Object> properties);

    public abstract SwitchColorSet switchColorSet();

    public abstract SwitchColorSet switchColorSet(Map<String, Object> properties);

    public abstract SwitchColorStartLevelChange switchColorStartLevelChange();

    public abstract SwitchColorStartLevelChange switchColorStartLevelChange(Map<String, Object> properties);

    public abstract SwitchColorStopLevelChange switchColorStopLevelChange();

    public abstract SwitchColorStopLevelChange switchColorStopLevelChange(Map<String, Object> properties);

    public abstract SwitchColorSupportedGet switchColorSupportedGet();

    public abstract SwitchColorSupportedGet switchColorSupportedGet(Map<String, Object> properties);

    public abstract SwitchColorSupportedReport switchColorSupportedReport();

    public abstract SwitchColorSupportedReport switchColorSupportedReport(Map<String, Object> properties);
}
