package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateTriggerRequest extends BaseBceRequest {

    /**
    * 函数BRN
    */
    @JsonProperty("Target")
    private String target;

    /**
    * 触发源
    */
    @JsonProperty("Source")
    private String source;

    /**
    * 触发器参数配置
    */
    @JsonProperty("Data")
    private RelationConfiguration data;

    public String getTarget() {
        return target;
    }

    public CreateTriggerRequest setTarget(String target) {
        this.target = target;
        return this;
    }

    public String getSource() {
        return source;
    }

    public CreateTriggerRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public RelationConfiguration getData() {
        return data;
    }

    public CreateTriggerRequest setData(RelationConfiguration data) {
        this.data = data;
        return this;
    }

}
