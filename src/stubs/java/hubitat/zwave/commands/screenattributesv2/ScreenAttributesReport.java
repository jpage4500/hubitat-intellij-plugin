package hubitat.zwave.commands.screenattributesv2;

import hubitat.zwave.Command;

public class ScreenAttributesReport extends Command {
    public Boolean escapeSequence;
    public Short numberOfCharactersPerLine;
    public Short numberOfLines;
    public Short numericalPresentationOfACharacter;
    public Short screenTimeout;
    public Short sizeOfLineBuffer;
}
