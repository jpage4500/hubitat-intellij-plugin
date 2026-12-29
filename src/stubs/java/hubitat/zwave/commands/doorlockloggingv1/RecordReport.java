package hubitat.zwave.commands.doorlockloggingv1;

import hubitat.zwave.Command;

import java.util.List;

public class RecordReport extends Command {
    public Short day;
    public Short eventType;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Short recordNumber;
    public Short recordStatus;
    public Short secondLocalTime;
    public List<Short> userCode;
    public Short userCodeLength;
    public Short userIdentifier;
    public Integer year;
}
