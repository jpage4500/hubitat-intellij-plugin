package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.crc16encapv1.Crc16Encap;

import java.util.Map;

/** zwave.crc16EncapV1: the commands of Z-Wave command class crc16encapv1, eg: zwave.crc16EncapV1.crc16Encap() */
public abstract class Crc16EncapV1 {
    public abstract Crc16Encap crc16Encap();

    public abstract Crc16Encap crc16Encap(Map<String, Object> properties);
}
