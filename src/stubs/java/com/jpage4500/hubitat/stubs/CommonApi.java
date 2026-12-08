package com.jpage4500.hubitat.stubs;

import com.hubitat.hub.domain.Location;

import java.util.Date;
import java.util.Map;
import java.util.TimeZone;

/** Available in both apps and drivers. */
public abstract class CommonApi {
    /** writes to the hub's Logs page: log.debug "message" */
    public Log log;

    /** values of the inputs in preferences, by input name */
    public Map<String, Object> settings;

    /** persistent storage, saved when the method returns */
    public Map<String, Object> state;

    public Location location;

    // ---- preferences { .. } ----

    public abstract void preferences(Object closure);

    public abstract void section(Object closure);

    public abstract void section(String title, Object closure);

    /** input name: "debugLog", type: "bool", title: "Debug logging", defaultValue: false */
    public abstract void input(Map<String, Object> options);

    /** input "debugLog", "bool", title: "Debug logging" */
    public abstract void input(Map<String, Object> options, String name, String type);

    public abstract void input(String name, String type);

    // ---- scheduling ----

    /** run handler (a method name) after delay seconds */
    public abstract void runIn(long delaySeconds, String handler);

    /** options: [overwrite: false, data: [..]] */
    public abstract void runIn(long delaySeconds, String handler, Map<String, Object> options);

    public abstract void runInMillis(long delayMillis, String handler);

    public abstract void runInMillis(long delayMillis, String handler, Map<String, Object> options);

    public abstract void runEvery1Minute(String handler);

    public abstract void runEvery5Minutes(String handler);

    public abstract void runEvery10Minutes(String handler);

    public abstract void runEvery15Minutes(String handler);

    public abstract void runEvery30Minutes(String handler);

    public abstract void runEvery1Hour(String handler);

    public abstract void runEvery3Hours(String handler);

    /** cron expression (Quartz format) or a Date */
    public abstract void schedule(Object cronOrDate, String handler);

    public abstract void schedule(Object cronOrDate, String handler, Map<String, Object> options);

    /** cancel all scheduled jobs */
    public abstract void unschedule();

    public abstract void unschedule(String handler);

    public abstract void pauseExecution(long millis);

    // ---- HTTP ----

    public abstract void httpGet(Object uriOrParams, Object closure);

    public abstract void httpPost(Object uriOrParams, Object closure);

    public abstract void httpPut(Object uriOrParams, Object closure);

    public abstract void httpDelete(Map<String, Object> params, Object closure);

    /** handler is called with (response, data) when the request completes */
    public abstract void asynchttpGet(String handler, Map<String, Object> params);

    public abstract void asynchttpGet(String handler, Map<String, Object> params, Map<String, Object> data);

    public abstract void asynchttpPost(String handler, Map<String, Object> params);

    public abstract void asynchttpPost(String handler, Map<String, Object> params, Map<String, Object> data);

    // ---- misc ----

    /** milliseconds since the epoch */
    public abstract long now();

    public abstract Object parseJson(String json);

    public abstract Date timeToday(String timeString, TimeZone timeZone);

    public abstract Date toDateTime(String dateTimeString);

    public abstract String getTemperatureScale();

    public abstract void sendLocationEvent(Map<String, Object> properties);
}
