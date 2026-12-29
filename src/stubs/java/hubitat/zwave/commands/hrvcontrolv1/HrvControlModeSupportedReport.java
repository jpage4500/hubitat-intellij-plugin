package hubitat.zwave.commands.hrvcontrolv1;

import hubitat.zwave.Command;

public class HrvControlModeSupportedReport extends Command {
    public Boolean demandAutomatic;
    public Boolean energySavingsMode;
    public Boolean manual;
    public Short manualControlSupported;
    public Boolean off;
    public Boolean schedule;
    public static final Short MANUAL_CONTROL_SUPPORTED_BYPASS_AUTO = 1;
    public static final Short MANUAL_CONTROL_SUPPORTED_BYPASS_OPEN_CLOSE = 0;
    public static final Short MANUAL_CONTROL_SUPPORTED_MODULATED_BYPASS = 2;
    public static final Short MANUAL_CONTROL_SUPPORTED_VENTILATION_RATE = 3;
}
