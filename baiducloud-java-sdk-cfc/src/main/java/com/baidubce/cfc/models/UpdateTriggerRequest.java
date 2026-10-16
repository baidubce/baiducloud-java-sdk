package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTriggerRequest extends BaseBceRequest {

    /**
    * 触发器Id
    */
    @JsonProperty("RelationId")
    private String relationId;

    @JsonProperty("Sid")
    private String sid;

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

    public String getRelationId() {
        return relationId;
    }

    public UpdateTriggerRequest setRelationId(String relationId) {
        this.relationId = relationId;
        return this;
    }

    public String getSid() {
        return sid;
    }

    public UpdateTriggerRequest setSid(String sid) {
        this.sid = sid;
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

    public RelationConfiguration getData() {
        return data;
    }

    public UpdateTriggerRequest setData(RelationConfiguration data) {
        this.data = data;
        return this;
    }

}
