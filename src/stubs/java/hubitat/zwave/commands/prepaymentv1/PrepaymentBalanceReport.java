package hubitat.zwave.commands.prepaymentv1;

import hubitat.zwave.Command;

public class PrepaymentBalanceReport extends Command {
    public Short balancePrecision;
    public Short balanceType;
    public Integer balanceValue;
    public Integer currency;
    public Integer debt;
    public Short debtPrecision;
    public Short debtRecoveryPercentage;
    public Integer emerCredit;
    public Short emerCreditPrecision;
    public Short meterType;
    public Short scale;
}
