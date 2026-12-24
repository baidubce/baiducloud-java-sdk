package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTriggerRequest extends BaseBceRequest {

    /**
    * 从 ListTriggers 返回的对应关系中取得。更新定时触发器时使用该值定位规则。
    */
    @JsonProperty("RelationId")
    private String relationId;

    /**
    * 关联策略的语句 ID。
    */
    @JsonProperty("Sid")
    private String sid;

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
