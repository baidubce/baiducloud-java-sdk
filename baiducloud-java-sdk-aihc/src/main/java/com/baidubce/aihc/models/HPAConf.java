package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HPAConf {
    /**
     * timeBased
     */
    private TimeBasedScaleConf timeBased;

    /**
     * metricBased
     */
    private MetricBasedScaleConf metricBased;

    public HPAConf setTimeBased(TimeBasedScaleConf timeBased) {
        this.timeBased = timeBased;
        return this;
    }

    public TimeBasedScaleConf getTimeBased() {
        return this.timeBased;
    }

    public HPAConf setMetricBased(MetricBasedScaleConf metricBased) {
        this.metricBased = metricBased;
        return this;
    }

    public MetricBasedScaleConf getMetricBased() {
        return this.metricBased;
    }

    @Override
    public String toString() {
        return "HPAConf{" + "timeBased=" + timeBased + "\n" + "metricBased=" + metricBased + "\n" + "}";
    }

}