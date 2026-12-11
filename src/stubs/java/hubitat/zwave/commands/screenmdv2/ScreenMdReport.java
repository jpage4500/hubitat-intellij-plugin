package hubitat.zwave.commands.screenmdv2;

import hubitat.zwave.Command;

public class ScreenMdReport extends Command {
    public Short charPresentation;
    public Boolean moreData;
    public Short screenSettings;
    public Boolean screenTimeout;
}
