package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PublicModelConf {
    /**
     * 选填。是否关联公共模型
     */
    private Boolean enable;

    /**
     * 选填。公共模型ID
     */
    private String modelId;

    /**
     * 选填。推理引擎
     */
    private String engine;

    /**
     * 选填。使用场景
     */
    private String scenario;

    public PublicModelConf setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public PublicModelConf setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }

    public String getModelId() {
        return this.modelId;
    }

    public PublicModelConf setEngine(String engine) {
        this.engine = engine;
        return this;
    }

    public String getEngine() {
        return this.engine;
    }

    public PublicModelConf setScenario(String scenario) {
        this.scenario = scenario;
        return this;
    }

    public String getScenario() {
        return this.scenario;
    }

    @Override
    public String toString() {
        return "PublicModelConf{" + "enable=" + enable + "\n" + "modelId=" + modelId + "\n" + "engine=" + engine + "\n" + "scenario=" + scenario + "\n" + "}";
    }

}