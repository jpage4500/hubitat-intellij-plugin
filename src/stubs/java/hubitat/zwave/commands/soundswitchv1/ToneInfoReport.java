package hubitat.zwave.commands.soundswitchv1;

import hubitat.zwave.Command;

public class ToneInfoReport extends Command {
    public Short toneIdentifier;
    public Integer toneDuration;
    public String toneName;
    public Short nameLength;
}
