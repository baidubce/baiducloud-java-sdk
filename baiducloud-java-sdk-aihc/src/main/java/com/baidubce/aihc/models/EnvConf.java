package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnvConf {
    /**
     * 选填。该环境变量是否可见；false时，无服务写权限的调用者读取服务配置会得到脱敏值
     */
    private Boolean visible;

    public EnvConf setVisible(Boolean visible) {
        this.visible = visible;
        return this;
    }

    public Boolean getVisible() {
        return this.visible;
    }

    @Override
    public String toString() {
        return "EnvConf{" + "visible=" + visible + "\n" + "}";
    }

}