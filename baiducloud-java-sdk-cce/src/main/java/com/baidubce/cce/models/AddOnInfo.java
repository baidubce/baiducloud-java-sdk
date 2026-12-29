package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddOnInfo {
    /**
     * meta
     */
    private Meta meta;

    /**
     * instance
     */
    private AddOnInstance instance;

    /**
     * 如果组件允许多实例部署，则为该组件全部部署实例。通常不会使用到该字段。
     */
    private List<AddOnInstance> multiInstances;

    public AddOnInfo setMeta(Meta meta) {
        this.meta = meta;
        return this;
    }

    public Meta getMeta() {
        return this.meta;
    }

    public AddOnInfo setInstance(AddOnInstance instance) {
        this.instance = instance;
        return this;
    }

    public AddOnInstance getInstance() {
        return this.instance;
    }

    public AddOnInfo setMultiInstances(List<AddOnInstance> multiInstances) {
        this.multiInstances = multiInstances;
        return this;
    }

    public List<AddOnInstance> getMultiInstances() {
        return this.multiInstances;
    }

    @Override
    public String toString() {
        return "AddOnInfo{" + "meta=" + meta + "\n" + "instance=" + instance + "\n" + "multiInstances=" + multiInstances + "\n" + "}";
    }

}