package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LlmSchedulerConf {
    /**
     * 选填。是否启用调度器，默认false。只有为true时才校验下面的字段
     */
    private Boolean enable;

    /**
     * 条件必填。启用时必填，副本数，必须大于等于1
     */
    private Integer replicas;

    /**
     * resourceSpec
     */
    private SchedResSpec resourceSpec;

    /**
     * 选填。调度策略，可选空字符串、pd_split、random、round_robin、prefix_aware；power_of_two当前校验不接受
     */
    private String policy;

    /**
     * pdPolicy
     */
    private PdSchedPolicy pdPolicy;

    /**
     * 选填。推理引擎，PD场景建议sglang；基础校验不强制为单一引擎
     */
    private String inferEngine;

    public LlmSchedulerConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public LlmSchedulerConf setReplicas(Integer replicas) {
        this.replicas = replicas;
        return this;
    }

    public Integer getReplicas() {
        return this.replicas;
    }

    public LlmSchedulerConf setResourceSpec(SchedResSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }

    public SchedResSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public LlmSchedulerConf setPolicy(String policy) {
        this.policy = policy;
        return this;
    }

    public String getPolicy() {
        return this.policy;
    }

    public LlmSchedulerConf setPdPolicy(PdSchedPolicy pdPolicy) {
        this.pdPolicy = pdPolicy;
        return this;
    }

    public PdSchedPolicy getPdPolicy() {
        return this.pdPolicy;
    }

    public LlmSchedulerConf setInferEngine(String inferEngine) {
        this.inferEngine = inferEngine;
        return this;
    }

    public String getInferEngine() {
        return this.inferEngine;
    }

    @Override
    public String toString() {
        return "LlmSchedulerConf{" + "enable=" + enable + "\n" + "replicas=" + replicas + "\n" + "resourceSpec=" + resourceSpec + "\n" + "policy=" + policy + "\n" + "pdPolicy="
                + pdPolicy + "\n" + "inferEngine=" + inferEngine + "\n" + "}";
    }

}