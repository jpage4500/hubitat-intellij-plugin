package hubitat.zigbee;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * The zigbee object in a driver. Most methods return a list of commands for the hub to send: return them from a
 * command method, or sendHubCommand(new HubMultiAction(cmds, Protocol.ZIGBEE))
 */
public abstract class Zigbee {
    public abstract ZigbeeCluster clusterLookup(int value);

    public abstract ZigbeeCluster clusterLookup(String value);

    public abstract List<String> on();

    public abstract List<String> on(int delay);

    public abstract List<String> off();

    public abstract List<String> off(int delay);

    public abstract List<String> groupOn(Integer groupId);

    public abstract List<String> groupOn(Integer groupId, int delay);

    public abstract List<String> groupOff(Integer groupId);

    public abstract List<String> groupOff(Integer groupId, int delay);

    /** a message from parse(String description): [cluster: .., attrId: .., value: ..] */
    public abstract Map<String, Object> parseDescriptionAsMap(String description);

    public abstract List<String> onOffRefresh();

    public abstract List<String> onOffConfig();

    public abstract List<String> onOffConfig(Integer minReportTime, Integer maxReportTime);

    public abstract List<String> levelRefresh();

    public abstract List<String> levelRefresh(int delay);

    public abstract List<String> levelConfig();

    public abstract List<String> colorTemperatureRefresh();

    public abstract List<String> colorTemperatureRefresh(int delay);

    public abstract List<String> colorTemperatureConfig();

    public abstract List<String> batteryConfig();

    public abstract List<String> refreshData(String attr1, String attr2);

    public abstract List<String> electricMeasurementPowerRefresh();

    public abstract List<String> electricMeasurementPowerRefresh(int delay);

    public abstract List<String> setColorTemperature(Object value);

    public abstract List<String> setColorTemperature(Object value, int delay);

    public abstract List<String> setGroupColorTemperature(Integer groupId, Object value);

    public abstract List<String> setGroupColorTemperature(Integer groupId, Object value, int delay);

    public abstract List<String> setSaturation(Integer value);

    public abstract List<String> setSaturation(Integer value, int delay);

    public abstract List<String> setHue(Integer value);

    public abstract List<String> setHue(Integer value, int delay);

    public abstract List<String> setColor(Map<String, Object> value);

    public abstract List<String> setColor(Map<String, Object> value, int delay);

    public abstract List<String> setLevel(BigDecimal level);

    public abstract List<String> setLevel(Integer level);

    public abstract List<String> setLevel(Integer level, Integer rate);

    public abstract List<String> setGroupLevel(Integer groupId, BigDecimal level);

    public abstract List<String> setGroupLevel(Integer groupId, Integer level);

    public abstract List<String> setGroupLevel(Integer groupId, BigDecimal level, BigDecimal rate);

    public abstract List<String> setGroupLevel(Integer groupId, Integer level, Integer rate);

    public abstract List<String> temperatureConfig();

    public abstract List<String> temperatureConfig(Integer minReportTime, Integer maxReportTime);

    public abstract List<String> configureReporting(Integer clusterId, Integer attributeId, Integer dataType,
                                                    Integer minReportTime, Integer maxReportTime);

    public abstract List<String> configureReporting(Integer clusterId, Integer attributeId, Integer dataType,
                                                    Integer minReportTime, Integer maxReportTime,
                                                    Integer reportableChange);

    /** additionalParams: [mfgCode: "0x1234", destEndpoint: 0x01] */
    public abstract List<String> configureReporting(Integer clusterId, Integer attributeId, Integer dataType,
                                                    Integer minReportTime, Integer maxReportTime,
                                                    Integer reportableChange, Map<String, Object> additionalParams);

    public abstract List<String> configureReporting(Integer clusterId, Integer attributeId, Integer dataType,
                                                    Integer minReportTime, Integer maxReportTime,
                                                    Integer reportableChange, Map<String, Object> additionalParams,
                                                    int delay);

    public abstract List<String> enrollResponse();

    public abstract List<String> command(Integer cluster, Integer command, String... payload);

    public abstract List<String> command(Integer cluster, Integer command, Map<String, Object> additionalParams,
                                         String... payload);

    public abstract List<String> command(Integer cluster, Integer command, Map<String, Object> additionalParams,
                                         int delay, String... payload);

    public abstract List<String> readAttribute(Integer cluster, Integer attributeId);

    public abstract List<String> readAttribute(Integer cluster, Integer attributeId, Map<String, Object> additionalParams);

    public abstract List<String> readAttribute(Integer cluster, Integer attributeId, Map<String, Object> additionalParams,
                                               int delay);

    public abstract List<String> readAttribute(Integer cluster, List<Integer> attributeIds);

    public abstract List<String> readAttribute(Integer cluster, List<Integer> attributeIds,
                                               Map<String, Object> additionalParams);

    public abstract List<String> readAttribute(Integer cluster, List<Integer> attributeIds,
                                               Map<String, Object> additionalParams, int delay);

    public abstract List<String> writeAttribute(Integer cluster, Integer attributeId, Integer dataType, Object value);

    public abstract List<String> writeAttribute(Integer cluster, Integer attributeId, Integer dataType, Object value,
                                                Map<String, Object> additionalParams);

    public abstract List<String> writeAttribute(Integer cluster, Integer attributeId, Integer dataType, Object value,
                                                Map<String, Object> additionalParams, int delay);

    /** a known event (on/off, level..) from parse(String description), or null */
    public abstract Map<String, Object> getEvent(String description);

    public abstract Map<String, Object> getKnownDescription(String description);

    public abstract ZoneStatus parseZoneStatus(String description);

    public abstract SmartShield parse(String description);

    public abstract String convertToHexString(Integer value, Integer width);

    public abstract Integer convertHexToInt(String value);

    public abstract String hex2String(String value);

    public abstract String swapOctets(String bytes);
}
