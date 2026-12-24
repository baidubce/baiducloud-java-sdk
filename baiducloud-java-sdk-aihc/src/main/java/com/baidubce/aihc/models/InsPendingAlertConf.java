package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsPendingAlertConf {
    /**
     * 选填。是否开启Pending告警，默认false
     */
    private Boolean enable;

    /**
     * 选填。Pending持续时间阈值，单位分钟
     */
    private Integer durationMin;

    public InsPendingAlertConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public InsPendingAlertConf setDurationMin(Integer durationMin) {
        this.durationMin = durationMin;
        return this;
    }

    public Integer getDurationMin() {
        return this.durationMin;
    }

    @Override
    public String toString() {
        return "InsPendingAlertConf{" + "enable=" + enable + "\n" + "durationMin=" + durationMin + "\n" + "}";
    }

}