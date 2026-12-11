package com.jpage4500.hubitat;

import com.jpage4500.hubitat.utils.GroovyText;
import com.jpage4500.hubitat.utils.TextUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Methods the hub calls by name, so the IDE shouldn't report them as unused:
 * <ul>
 * <li>lifecycle methods: installed(), updated(), parse() ..</li>
 * <li>a driver's commands: those of its capabilities (capability "Switch" -> on(), off()) and command "name"</li>
 * <li>handlers named in a string: runIn(60, "refresh"), subscribe(dev, "switch", "switchHandler"),
 * page(name: "mainPage"), mappings { path("/x") { action: [GET: "listDevices"] } }</li>
 * </ul>
 * Pure text, no IntelliJ classes.
 */
public final class HubitatCallbacks {
    /** called by the hub in apps and drivers */
    private static final List<String> COMMON = List.of("installed", "updated", "uninstalled");

    private static final List<String> APP = List.of("appButtonHandler", "deviceDeleted", "childUninstalled");

    /** parse(): incoming messages; *Status(): interface callbacks (webSocket, rawSocket, MQTT, telnet, EventStream) */
    private static final List<String> DRIVER = List.of("parse", "zwaveEvent", "zigbeeEvent",
            "webSocketStatus", "socketStatus", "mqttClientStatus", "telnetStatus", "eventStreamStatus");

    /** capability (lowercase, no spaces) -> its commands */
    private static final Map<String, List<String>> CAPABILITY_COMMANDS = new HashMap<>();

    static {
        capability("Alarm", "both", "off", "siren", "strobe");
        capability("AudioNotification", "playText", "playTextAndRestore", "playTextAndResume", "playTrack",
                "playTrackAndRestore", "playTrackAndResume");
        capability("AudioVolume", "mute", "unmute", "setVolume", "volumeUp", "volumeDown");
        capability("Bulb", "on", "off");
        capability("ChangeLevel", "startLevelChange", "stopLevelChange");
        capability("Chime", "playSound", "stop");
        capability("ColorControl", "setColor", "setHue", "setSaturation");
        capability("ColorTemperature", "setColorTemperature");
        capability("Configuration", "configure");
        capability("Consumable", "setConsumableStatus");
        capability("DoorControl", "open", "close");
        capability("DoubleTapableButton", "doubleTap");
        capability("FanControl", "setSpeed", "cycleSpeed");
        capability("Flash", "flash");
        capability("GarageDoorControl", "open", "close");
        capability("HealthCheck", "ping");
        capability("HoldableButton", "hold");
        capability("ImageCapture", "take");
        capability("Initialize", "initialize");
        capability("LevelPreset", "presetLevel");
        capability("Light", "on", "off");
        capability("LightEffects", "setEffect", "setNextEffect", "setPreviousEffect");
        capability("Lock", "lock", "unlock");
        capability("LockCodes", "deleteCode", "getCodes", "setCode", "setCodeLength");
        capability("MediaController", "getAllActivities", "getCurrentActivity", "startActivity");
        capability("MediaInputSource", "setInputSource");
        capability("MediaTransport", "play", "pause", "stop");
        capability("Momentary", "push");
        capability("MusicPlayer", "mute", "nextTrack", "pause", "play", "playTrack", "previousTrack", "restoreTrack",
                "resumeTrack", "setLevel", "setTrack", "stop", "unmute");
        capability("Notification", "deviceNotification");
        capability("Outlet", "on", "off");
        capability("Polling", "poll");
        capability("PushableButton", "push");
        capability("Refresh", "refresh");
        capability("ReleasableButton", "release");
        capability("RelaySwitch", "on", "off");
        capability("SecurityKeypad", "armAway", "armHome", "armNight", "disarm", "deleteCode", "getCodes", "setCode",
                "setCodeLength", "setEntryDelay", "setExitDelay");
        capability("SpeechSynthesis", "speak");
        capability("Switch", "on", "off");
        capability("SwitchLevel", "setLevel");
        capability("Thermostat", "auto", "cool", "emergencyHeat", "fanAuto", "fanCirculate", "fanOn", "heat", "off",
                "setCoolingSetpoint", "setHeatingSetpoint", "setSchedule", "setThermostatFanMode", "setThermostatMode");
        capability("ThermostatCoolingSetpoint", "setCoolingSetpoint");
        capability("ThermostatFanMode", "fanAuto", "fanCirculate", "fanOn", "setThermostatFanMode");
        capability("ThermostatHeatingSetpoint", "setHeatingSetpoint");
        capability("ThermostatMode", "auto", "cool", "emergencyHeat", "heat", "off", "setThermostatMode");
        capability("TimedSession", "cancel", "pause", "setTimeRemaining", "start", "stop");
        capability("Tone", "beep");
        capability("TV", "channelUp", "channelDown", "volumeUp", "volumeDown");
        capability("Valve", "open", "close");
        capability("VideoCamera", "flip", "mute", "off", "on", "unmute");
        capability("WindowBlind", "open", "close", "setPosition", "setTiltLevel", "startPositionChange",
                "stopPositionChange");
        capability("WindowShade", "open", "close", "setPosition", "startPositionChange", "stopPositionChange");
    }

    private static void capability(String name, String... commands) {
        CAPABILITY_COMMANDS.put(name.toLowerCase(Locale.ROOT), List.of(commands));
    }

    /** capability "Switch Level" / command "launchApp" - a quoted first argument */
    private static final Pattern DECLARATION_PATTERN =
            Pattern.compile("(?<![A-Za-z0-9_$.])(capability|command)\\s*\\(?\\s*[\"']([^\"']+)[\"']");

    /** a string that is just an identifier: "refresh", 'mainPage' */
    private static final Pattern IDENTIFIER_STRING_PATTERN = Pattern.compile("[\"']([A-Za-z_][A-Za-z0-9_]*)[\"']");

    private HubitatCallbacks() {
    }

    /**
     * @param text  the whole file
     * @param isApp true = app, false = driver, null = unknown or a library (both)
     * @return names of methods the hub (or a string in the code) calls by name
     */
    public static Set<String> methodNames(String text, Boolean isApp) {
        Set<String> names = new HashSet<>(COMMON);
        if (isApp == null || isApp) names.addAll(APP);
        if (isApp == null || !isApp) names.addAll(DRIVER);
        if (TextUtils.isEmpty(text)) return names;

        // comments blanked: "// runIn(60, "oldHandler")" doesn't count
        String source = GroovyText.blankComments(text, false);
        Matcher declaration = DECLARATION_PATTERN.matcher(source);
        while (declaration.find()) {
            String value = declaration.group(2).trim();
            if (declaration.group(1).equals("command")) {
                names.add(value);
            } else {
                List<String> commands = CAPABILITY_COMMANDS.get(value.replace(" ", "").toLowerCase(Locale.ROOT));
                if (commands != null) names.addAll(commands);
            }
        }

        Matcher string = IDENTIFIER_STRING_PATTERN.matcher(source);
        while (string.find()) names.add(string.group(1));
        return names;
    }
}
