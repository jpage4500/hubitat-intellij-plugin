package hubitat.zwave.commands.prepaymentv1;

import hubitat.zwave.Command;

public class PrepaymentBalanceGet extends Command {
    public Short balanceType;
    public static final Short BALANCE_TYPE_MONETARY = 1;
    public static final Short BALANCE_TYPE_UTILITY = 0;
}
