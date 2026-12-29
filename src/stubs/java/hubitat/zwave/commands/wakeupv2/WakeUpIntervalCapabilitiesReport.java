package hubitat.zwave.commands.wakeupv2;

import hubitat.zwave.Command;

public class WakeUpIntervalCapabilitiesReport extends Command {
    public Integer defaultWakeUpIntervalSeconds;
    public Integer maximumWakeUpIntervalSeconds;
    public Integer minimumWakeUpIntervalSeconds;
    public Integer wakeUpIntervalStepSeconds;
}
