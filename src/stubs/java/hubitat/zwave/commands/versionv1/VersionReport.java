package hubitat.zwave.commands.versionv1;

import hubitat.zwave.Command;

public class VersionReport extends Command {
    public Short applicationSubVersion;
    public Short applicationVersion;
    public Short zWaveLibraryType;
    public Short zWaveProtocolSubVersion;
    public Short zWaveProtocolVersion;
}
