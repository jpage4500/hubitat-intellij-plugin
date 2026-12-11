package hubitat.zwave.commands.centralscenev2;

import hubitat.zwave.Command;

import java.util.List;

public class CentralSceneSupportedReport extends Command {
    public Boolean identical;
    public List<Short> supportedKeyAttributes;
    public Short supportedScenes;
}
