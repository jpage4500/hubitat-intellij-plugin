package com.jpage4500.hubitat.models;

public class InstallRequest {
    public String source;
    /** null for a library (omitted from the JSON: GsonHelper doesn't serialize nulls) */
    public Integer version = 1;
}

/*
     {
       "source": "CODE HERE",
       "version": 1
     }
*/