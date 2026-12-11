package hubitat.zwave.commands.geographiclocationv1;

import hubitat.zwave.Command;

public class GeographicLocationReport extends Command {
    public Boolean latSign;
    public Short latitudeDegrees;
    public Short latitudeMinutes;
    public Boolean longSign;
    public Short longitudeDegrees;
    public Short longitudeMinutes;
}
