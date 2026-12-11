package hubitat.zwave.commands.timev2;

import hubitat.zwave.Command;

public class TimeOffsetReport extends Command {
    public Short dayEndDst;
    public Short dayStartDst;
    public Short hourEndDst;
    public Short hourStartDst;
    public Short hourTzo;
    public Short minuteOffsetDst;
    public Short minuteTzo;
    public Short monthEndDst;
    public Short monthStartDst;
    public Short signOffsetDst;
    public Short signTzo;
}
