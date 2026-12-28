package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AlarmEventMetric {
    /**
     * 查询指标数据使用的指标名。
     */
    private String name;

    /**
     * 与 locale 对应的展示名称。
     */
    private String displayName;

    /**
     * 指标原始阈值。无固定阈值时可为 null。
     */
    private Double threshold;

    /**
     * 原始阈值单位。
     */
    private String unit;

    /**
     * 按展示单位换算后的阈值。无固定阈值时可为 null。
     */
    private Double displayThreshold;

    /**
     * 展示单位，例如 ms。
     */
    private String displayUnit;

    public AlarmEventMetric setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AlarmEventMetric setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public AlarmEventMetric setThreshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }

    public Double getThreshold() {
        return this.threshold;
    }

    public AlarmEventMetric setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    public String getUnit() {
        return this.unit;
    }

    public AlarmEventMetric setDisplayThreshold(Double displayThreshold) {
        this.displayThreshold = displayThreshold;
        return this;
    }

    public Double getDisplayThreshold() {
        return this.displayThreshold;
    }

    public AlarmEventMetric setDisplayUnit(String displayUnit) {
        this.displayUnit = displayUnit;
        return this;
    }

    public String getDisplayUnit() {
        return this.displayUnit;
    }

    @Override
    public String toString() {
        return "AlarmEventMetric{" + "name=" + name + "\n" + "displayName=" + displayName + "\n" + "threshold=" + threshold + "\n" + "unit=" + unit + "\n" + "displayThreshold="
                + displayThreshold + "\n" + "displayUnit=" + displayUnit + "\n" + "}";
    }

}