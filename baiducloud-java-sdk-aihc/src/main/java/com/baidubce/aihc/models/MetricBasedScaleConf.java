package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MetricBasedScaleConf {
    /**
     * 选填。是否开启按指标扩缩容，默认false
     */
    private Boolean enable;

    /**
     * 开启时必填。最小实例数，>=1
     */
    private Integer minInstances;

    /**
     * 开启时必填。最大实例数，>=minInstances
     */
    private Integer maxInstances;

    /**
     * scaleIndicators
     */
    private ScaleIndicators scaleIndicators;

    /**
     * 选填。扩容稳定窗口，单位秒，>=0
     */
    private Integer scaleOutDuration;

    /**
     * 选填。缩容稳定窗口，单位秒，>=0
     */
    private Integer scaleInDuration;

    public MetricBasedScaleConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public MetricBasedScaleConf setMinInstances(Integer minInstances) {
        this.minInstances = minInstances;
        return this;
    }

    public Integer getMinInstances() {
        return this.minInstances;
    }

    public MetricBasedScaleConf setMaxInstances(Integer maxInstances) {
        this.maxInstances = maxInstances;
        return this;
    }

    public Integer getMaxInstances() {
        return this.maxInstances;
    }

    public MetricBasedScaleConf setScaleIndicators(ScaleIndicators scaleIndicators) {
        this.scaleIndicators = scaleIndicators;
        return this;
    }

    public ScaleIndicators getScaleIndicators() {
        return this.scaleIndicators;
    }

    public MetricBasedScaleConf setScaleOutDuration(Integer scaleOutDuration) {
        this.scaleOutDuration = scaleOutDuration;
        return this;
    }

    public Integer getScaleOutDuration() {
        return this.scaleOutDuration;
    }

    public MetricBasedScaleConf setScaleInDuration(Integer scaleInDuration) {
        this.scaleInDuration = scaleInDuration;
        return this;
    }

    public Integer getScaleInDuration() {
        return this.scaleInDuration;
    }

    @Override
    public String toString() {
        return "MetricBasedScaleConf{" + "enable=" + enable + "\n" + "minInstances=" + minInstances + "\n" + "maxInstances=" + maxInstances + "\n" + "scaleIndicators="
                + scaleIndicators + "\n" + "scaleOutDuration=" + scaleOutDuration + "\n" + "scaleInDuration=" + scaleInDuration + "\n" + "}";
    }

}