package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TimeBasedScaleConf {
    /**
     * 选填。是否开启定时扩缩容，默认false
     */
    private Boolean enable;

    /**
     * 开启时必填。定时规则列表
     */
    private List<TimeBasedScaleInfo> items;

    public TimeBasedScaleConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public TimeBasedScaleConf setItems(List<TimeBasedScaleInfo> items) {
        this.items = items;
        return this;
    }

    public List<TimeBasedScaleInfo> getItems() {
        return this.items;
    }

    @Override
    public String toString() {
        return "TimeBasedScaleConf{" + "enable=" + enable + "\n" + "items=" + items + "\n" + "}";
    }

}