package hubitat.zwave.commands.versionv3;

import hubitat.zwave.Command;

public class VersionReport extends Command {
    public Short applicationSubVersion;
    public Short applicationVersion;
    public Short firmware0SubVersion;
    public Short firmware0Version;
    public Short firmwareTargets;
    public Short hardwareVersion;
    public Short zWaveLibraryType;
    public Short zWaveProtocolSubVersion;
    public Short zWaveProtocolVersion;
}
