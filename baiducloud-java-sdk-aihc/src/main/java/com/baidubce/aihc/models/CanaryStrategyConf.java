package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CanaryStrategyConf {
    /**
     * 选填。滚动更新过程中超出预期的实例数量占预期实例数的百分比，省略整个canaryStrategy时默认25；显式填写时取值0～100，和maxUnavailable不能同时为0
     */
    private Integer maxSurge;

    /**
     * 选填。滚动更新过程中不可用实例的数量占预期实例数的百分比，省略整个canaryStrategy时默认25；显式填写时取值0～100，和maxSurge不能同时为0
     */
    private Integer maxUnavailable;

    public CanaryStrategyConf setMaxSurge(Integer maxSurge) {
        this.maxSurge = maxSurge;
        return this;
    }

    public Integer getMaxSurge() {
        return this.maxSurge;
    }

    public CanaryStrategyConf setMaxUnavailable(Integer maxUnavailable) {
        this.maxUnavailable = maxUnavailable;
        return this;
    }

    public Integer getMaxUnavailable() {
        return this.maxUnavailable;
    }

    @Override
    public String toString() {
        return "CanaryStrategyConf{" + "maxSurge=" + maxSurge + "\n" + "maxUnavailable=" + maxUnavailable + "\n" + "}";
    }

}