package hubitat.zwave.commands.metertblmonitorv2;

import hubitat.zwave.Command;

import java.util.List;

public class MeterTblTableIdReport extends Command {
    public List<Short> meterIdCharacter;
    public Short numberOfCharacters;
}
