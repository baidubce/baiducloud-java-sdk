package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgentTimeSeries {
    /**
     * 指标名。
     */
    private String metric;

    /**
     * 
     */
    private List<MetricDimension> dimensions;

    /**
     * 数据点列表。每个点依次为 Unix 秒级时间戳和指标值。
     */
    private List<List<Double>> data;

    public AgentTimeSeries setMetric(String metric) {
        this.metric = metric;
        return this;
    }

    public String getMetric() {
        return this.metric;
    }

    public AgentTimeSeries setDimensions(List<MetricDimension> dimensions) {
        this.dimensions = dimensions;
        return this;
    }

    public List<MetricDimension> getDimensions() {
        return this.dimensions;
    }

    public AgentTimeSeries setData(List<List<Double>> data) {
        this.data = data;
        return this;
    }

    public List<List<Double>> getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return "AgentTimeSeries{" + "metric=" + metric + "\n" + "dimensions=" + dimensions + "\n" + "data=" + data + "\n" + "}";
    }

}