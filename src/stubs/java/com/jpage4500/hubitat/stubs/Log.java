package com.jpage4500.hubitat.stubs;

/** {@code log}: writes to the hub's Logs page. */
public interface Log {
    void trace(Object message);

    void debug(Object message);

    void info(Object message);

    void warn(Object message);

    void error(Object message);
}
