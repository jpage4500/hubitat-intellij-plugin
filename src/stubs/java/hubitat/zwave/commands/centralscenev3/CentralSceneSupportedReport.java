package hubitat.zwave.commands.centralscenev3;

import hubitat.zwave.Command;

import java.util.List;

public class CentralSceneSupportedReport extends Command {
    public Boolean identical;
    public Boolean slowRefresh;
    public List<Short> supportedKeyAttributes;
    public Short supportedScenes;
}
