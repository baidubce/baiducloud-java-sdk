package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MigConf {
    /**
     * 选填。是否启用MIG，默认false
     */
    private Boolean enable;

    /**
     * 选填。MIG卡标签
     */
    private String cardLabel;

    /**
     * 开启时必填。MIG GPU产品标识，需符合Kubernetes标签值规则
     */
    private String gpuProduct;

    public MigConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public MigConf setCardLabel(String cardLabel) {
        this.cardLabel = cardLabel;
        return this;
    }

    public String getCardLabel() {
        return this.cardLabel;
    }

    public MigConf setGpuProduct(String gpuProduct) {
        this.gpuProduct = gpuProduct;
        return this;
    }

    public String getGpuProduct() {
        return this.gpuProduct;
    }

    @Override
    public String toString() {
        return "MigConf{" + "enable=" + enable + "\n" + "cardLabel=" + cardLabel + "\n" + "gpuProduct=" + gpuProduct + "\n" + "}";
    }

}