package hubitat.zwave.commands.ratetblmonitorv1;

import hubitat.zwave.Command;

import java.util.List;

public class RateTblReport extends Command {
    public Short consumptionPrecision;
    public Short consumptionScale;
    public Short dcpRateId;
    public Integer durationMinute;
    public Integer maxConsumptionValue;
    public Short maxDemandPrecision;
    public Short maxDemandScale;
    public Integer maxDemandValue;
    public Integer minConsumptionValue;
    public Short numberOfRateChar;
    public List<Short> rateCharacter;
    public Short rateParameterSetId;
    public Short rateType;
    public Short startHourLocalTime;
    public Short startMinuteLocalTime;
}
