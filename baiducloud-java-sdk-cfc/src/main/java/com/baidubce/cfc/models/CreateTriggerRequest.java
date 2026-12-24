package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateTriggerRequest extends BaseBceRequest {

    /**
    * 被触发函数的 BRN。API Gateway 触发器须使用 $LATEST 版本。
    */
    @JsonProperty("Target")
    private String target;

    /**
    * 触发源。API Gateway 格式为 api-gateway/分组ID/API名称。
    */
    @JsonProperty("Source")
    private String source;

    /**
    * data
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
