package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.usercodev1.UserCodeGet;
import hubitat.zwave.commands.usercodev1.UserCodeReport;
import hubitat.zwave.commands.usercodev1.UserCodeSet;
import hubitat.zwave.commands.usercodev1.UsersNumberGet;
import hubitat.zwave.commands.usercodev1.UsersNumberReport;

import java.util.Map;

/** zwave.userCodeV1: the commands of Z-Wave command class usercodev1, eg: zwave.userCodeV1.userCodeGet() */
public abstract class UserCodeV1 {
    public abstract UserCodeGet userCodeGet();

    public abstract UserCodeGet userCodeGet(Map<String, Object> properties);

    public abstract UserCodeReport userCodeReport();

    public abstract UserCodeReport userCodeReport(Map<String, Object> properties);

    public abstract UserCodeSet userCodeSet();

    public abstract UserCodeSet userCodeSet(Map<String, Object> properties);

    public abstract UsersNumberGet usersNumberGet();

    public abstract UsersNumberGet usersNumberGet(Map<String, Object> properties);

    public abstract UsersNumberReport usersNumberReport();

    public abstract UsersNumberReport usersNumberReport(Map<String, Object> properties);
}
