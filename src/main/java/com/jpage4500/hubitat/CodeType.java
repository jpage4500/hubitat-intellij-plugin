package com.jpage4500.hubitat;

/**
 * What a Hubitat source file is, and the hub's web IDE endpoints for it.
 * <p>
 * NOTE: the endpoints aren't symmetric: a driver is updated with /device/ideUpdate but created with /driver/..
 */
public enum CodeType {
    APP("app", "App", "/hub2/userAppTypes", "/app/ideUpdate", "/app"),
    DRIVER("driver", "Driver", "/hub2/userDeviceTypes", "/device/ideUpdate", "/driver"),
    LIBRARY("library", "Library", "/hub2/userLibraries", "/library/ideUpdate", "/library");

    /** for messages: "Looking up driver ID" */
    public final String label;
    public final String title;
    /** GET: list of [{id, name, namespace, ..}] */
    public final String listPath;
    /** POST ?id=N, body = source */
    public final String updatePath;
    /** GET <createBase>/create, then POST <createBase>/saveOrUpdateJson */
    public final String createBase;

    CodeType(String label, String title, String listPath, String updatePath, String createBase) {
        this.label = label;
        this.title = title;
        this.listPath = listPath;
        this.updatePath = updatePath;
        this.createBase = createBase;
    }

    /** null = can't tell; LIBRARY never comes from here (a library is known from its library(..) block) */
    public static CodeType fromIsApp(Boolean isApp) {
        if (isApp == null) return null;
        return isApp ? APP : DRIVER;
    }
}
