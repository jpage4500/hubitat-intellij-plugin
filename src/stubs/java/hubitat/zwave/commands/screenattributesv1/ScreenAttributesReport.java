package hubitat.zwave.commands.screenattributesv1;

import hubitat.zwave.Command;

public class ScreenAttributesReport extends Command {
    public Short numberOfCharactersPerLine;
    public Short numberOfLines;
    public Short numericalPresentationOfACharacter;
    public Short sizeOfLineBuffer;
}
