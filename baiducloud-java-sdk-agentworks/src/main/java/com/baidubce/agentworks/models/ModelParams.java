package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModelParams {
    /**
     * 采样温度。
     */
    private Double temperature;

    /**
     * 核采样 topP。
     */
    private Double topP;

    public ModelParams setTemperature(Double temperature) {
        this.temperature = temperature;
        return this;
    }

    public Double getTemperature() {
        return this.temperature;
    }

    public ModelParams setTopP(Double topP) {
        this.topP = topP;
        return this;
    }

    public Double getTopP() {
        return this.topP;
    }

    @Override
    public String toString() {
        return "ModelParams{" + "temperature=" + temperature + "\n" + "topP=" + topP + "\n" + "}";
    }

}