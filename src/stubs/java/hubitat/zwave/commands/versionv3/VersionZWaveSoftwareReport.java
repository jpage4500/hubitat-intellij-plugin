package hubitat.zwave.commands.versionv3;

import hubitat.zwave.Command;

public class VersionZWaveSoftwareReport extends Command {
    public Integer applicationBuild;
    public Integer applicationVersion;
    public Integer frameworkBuild;
    public Integer frameworkVersion;
    public Integer interfaceBuild;
    public Integer interfaceVersion;
    public Integer protocolBuild;
    public Integer protocolVersion;
    public Integer sdkVersion;
}
