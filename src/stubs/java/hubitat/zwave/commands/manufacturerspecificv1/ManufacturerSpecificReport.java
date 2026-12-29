package hubitat.zwave.commands.manufacturerspecificv1;

import hubitat.zwave.Command;

public class ManufacturerSpecificReport extends Command {
    public Integer manufacturerId;
    public String manufacturerName;
    public Integer productId;
    public Integer productTypeId;
}
