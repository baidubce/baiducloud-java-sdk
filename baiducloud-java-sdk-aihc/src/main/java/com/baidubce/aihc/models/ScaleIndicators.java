package com.baidubce.aihc.models;

import java.math.BigDecimal;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScaleIndicators {
    /**
     * 选填。内置指标及目标值，目标值取值1～100。key可选：cpu、memory、gpu（需使用加速卡，不支持华为芯片）、qps（仅networkType为aiGateway时可用）
     */
    private Map<String, Integer> defaultIndicators;

    /**
     * 选填。自定义Prometheus指标及目标值，需开启Prometheus采集（如容器暴露Metrics端口），目标值不能为0
     */
    private Map<String, BigDecimal> customIndicators;

    public ScaleIndicators setDefaultIndicators(Map<String, Integer> defaultIndicators) {
        this.defaultIndicators = defaultIndicators;
        return this;
    }

    public Map<String, Integer> getDefaultIndicators() {
        return this.defaultIndicators;
    }

    public ScaleIndicators setCustomIndicators(Map<String, BigDecimal> customIndicators) {
        this.customIndicators = customIndicators;
        return this;
    }

    public Map<String, BigDecimal> getCustomIndicators() {
        return this.customIndicators;
    }

    @Override
    public String toString() {
        return "ScaleIndicators{" + "defaultIndicators=" + defaultIndicators + "\n" + "customIndicators=" + customIndicators + "\n" + "}";
    }

}