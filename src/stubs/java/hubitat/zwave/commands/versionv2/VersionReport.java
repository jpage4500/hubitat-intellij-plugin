package hubitat.zwave.commands.versionv2;

import hubitat.zwave.Command;

import java.util.List;

public class VersionReport extends Command {
    public Short applicationSubVersion;
    public Short applicationVersion;
    public Short firmware0SubVersion;
    public Short firmware0Version;
    public Short firmwareTargets;
    public Short hardwareVersion;
    public List<Short> targetVersions;
    public Short zWaveLibraryType;
    public Short zWaveProtocolSubVersion;
    public Short zWaveProtocolVersion;
}
