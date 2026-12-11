package hubitat.zwave.commands.ipconfigurationv1;

import hubitat.zwave.Command;

public class IpConfigurationSet extends Command {
    public Boolean autoDns;
    public Boolean autoIp;
    public Integer dns1;
    public Integer dns2;
    public Integer gateway;
    public Integer ipAddress;
    public Integer subnetMask;
}
