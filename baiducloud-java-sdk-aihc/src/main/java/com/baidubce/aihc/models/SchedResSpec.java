package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SchedResSpec {
    /**
     * 必填。CPU核数，大于0
     */
    private Integer cpus;

    /**
     * 必填。内存大小，单位GiB，大于0
     */
    private Integer memory;

    public SchedResSpec setCpus(Integer cpus) {
        this.cpus = cpus;
        return this;
    }

    public Integer getCpus() {
        return this.cpus;
    }

    public SchedResSpec setMemory(Integer memory) {
        this.memory = memory;
        return this;
    }

    public Integer getMemory() {
        return this.memory;
    }

    @Override
    public String toString() {
        return "SchedResSpec{" + "cpus=" + cpus + "\n" + "memory=" + memory + "\n" + "}";
    }

}