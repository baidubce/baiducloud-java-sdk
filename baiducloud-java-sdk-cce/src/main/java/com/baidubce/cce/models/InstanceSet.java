package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceSet {
    /**
     * instanceSpec
     */
    private InstanceSpec instanceSpec;

    /**
     * 使用上述配置的节点数量. 当节点配置是已有节点时无需设置此值
     */
    private Integer count;

    public InstanceSet setInstanceSpec(InstanceSpec instanceSpec) {
        this.instanceSpec = instanceSpec;
        return this;
    }

    public InstanceSpec getInstanceSpec() {
        return this.instanceSpec;
    }

    public InstanceSet setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    @Override
    public String toString() {
        return "InstanceSet{" + "instanceSpec=" + instanceSpec + "\n" + "count=" + count + "\n" + "}";
    }

}