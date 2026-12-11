package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateRuleGroupRequest extends BaseBceRequest {

    /**
    * trafficMirrorRuleGroupId
    */
    @JsonIgnore
    private String trafficMirrorRuleGroupId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * action
    */
    @JsonIgnore
    private String action;

    /**
    * 流量镜像筛选条件的名称，限制：大小写字母、数字，中文以及-_/.特殊字符，必须以字母、中文开头，长度1-65
    */
    private String name;

    /**
    * 流量镜像筛选条件的描述，长度1-200
    */
    private String description;

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public UpdateRuleGroupRequest setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public UpdateRuleGroupRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getAction() {
        return action;
    }

    public UpdateRuleGroupRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateRuleGroupRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateRuleGroupRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
