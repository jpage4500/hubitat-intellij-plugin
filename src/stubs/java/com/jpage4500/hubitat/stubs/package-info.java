/**
 * What a Hubitat app or driver can call without an import: log, settings, state, runIn(), sendEvent(), input()...
 * <p>
 * Not real classes on the hub. The plugin offers their fields and methods as if the script declared them:
 * {@link com.jpage4500.hubitat.stubs.CommonApi} in every Hubitat file, plus
 * {@link com.jpage4500.hubitat.stubs.DriverApi} in a driver or {@link com.jpage4500.hubitat.stubs.AppApi} in an
 * app. Fields are properties ({@code log.debug}), methods are calls.
 * <p>
 * Closures are typed Object so the stubs don't need Groovy on the classpath.
 */
package com.jpage4500.hubitat.stubs;
