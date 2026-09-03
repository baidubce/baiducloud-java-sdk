package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTriggerRequest extends BaseBceRequest {

    /**
    * 触发器Id
    */
    @JsonProperty("RelationId")
    private String relationId;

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
    private Map<String, String> data;

    public String getRelationId() {
        return relationId;
    }

    public UpdateTriggerRequest setRelationId(String relationId) {
        this.relationId = relationId;
        return this;
    }

    public String getTarget() {
        return target;
    }

    public UpdateTriggerRequest setTarget(String target) {
        this.target = target;
        return this;
    }

    public String getSource() {
        return source;
    }

    public UpdateTriggerRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public Map<String, String> getData() {
        return data;
    }

    public UpdateTriggerRequest setData(Map<String, String> data) {
        this.data = data;
        return this;
    }

}
