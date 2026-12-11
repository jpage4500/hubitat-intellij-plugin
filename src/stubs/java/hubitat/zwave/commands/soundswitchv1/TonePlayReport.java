package hubitat.zwave.commands.soundswitchv1;

import hubitat.zwave.Command;

public class TonePlayReport extends Command {
    public Short toneIdentifier;
    public Short volume;
}
