package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Model {
    /**
     * 模型 ID，取自「查询模型列表」接口。平台预置模型直接填 modelId；使用账号自建模型时，先通过「新建自定义模型接入点」注册，再填该接入点的 modelName。
     */
    private String modelId;

    /**
     * params
     */
    private ModelParams params;

    public Model setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }

    public String getModelId() {
        return this.modelId;
    }

    public Model setParams(ModelParams params) {
        this.params = params;
        return this;
    }

    public ModelParams getParams() {
        return this.params;
    }

    @Override
    public String toString() {
        return "Model{" + "modelId=" + modelId + "\n" + "params=" + params + "\n" + "}";
    }

}