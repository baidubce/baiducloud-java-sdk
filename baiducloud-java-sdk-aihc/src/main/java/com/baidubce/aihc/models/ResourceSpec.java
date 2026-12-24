package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResourceSpec {
    /**
     * cpu核数
     */
    private Integer cpus;

    /**
     * 内存大小，单位GiB
     */
    private Integer memory;

    /**
     * 加速卡数量（整数）
     */
    private Integer acceleratorCount;

    /**
     * 加速卡数量，支持小数卡；存量服务可能不返回
     */
    private Float acceleratorCards;

    /**
     * 加速芯片类型
     */
    private String acceleratorType;

    public ResourceSpec setCpus(Integer cpus) {
        this.cpus = cpus;
        return this;
    }

    public Integer getCpus() {
        return this.cpus;
    }

    public ResourceSpec setMemory(Integer memory) {
        this.memory = memory;
        return this;
    }

    public Integer getMemory() {
        return this.memory;
    }

    public ResourceSpec setAcceleratorCount(Integer acceleratorCount) {
        this.acceleratorCount = acceleratorCount;
        return this;
    }

    public Integer getAcceleratorCount() {
        return this.acceleratorCount;
    }

    public ResourceSpec setAcceleratorCards(Float acceleratorCards) {
        this.acceleratorCards = acceleratorCards;
        return this;
    }

    public Float getAcceleratorCards() {
        return this.acceleratorCards;
    }

    public ResourceSpec setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }

    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    @Override
    public String toString() {
        return "ResourceSpec{" + "cpus=" + cpus + "\n" + "memory=" + memory + "\n" + "acceleratorCount=" + acceleratorCount + "\n" + "acceleratorCards=" + acceleratorCards + "\n"
                + "acceleratorType=" + acceleratorType + "\n" + "}";
    }

}