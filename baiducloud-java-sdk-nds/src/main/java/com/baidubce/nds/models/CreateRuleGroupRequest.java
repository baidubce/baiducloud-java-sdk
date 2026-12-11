package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateRuleGroupRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 流量镜像筛选条件的名称，限制：大小写字母、数字，中文以及-_/.特殊字符，必须以字母、中文开头，长度1-65
    */
    private String name;

    /**
    * 流量镜像筛选条件的描述，长度1-200
    */
    private String description;

    /**
    * 流量镜像筛选条件规则，列表长度不超过10
    */
    private List<TrafficMirrorRule> rules;

    public String getClientToken() {
        return clientToken;
    }

    public CreateRuleGroupRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateRuleGroupRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateRuleGroupRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<TrafficMirrorRule> getRules() {
        return rules;
    }

    public CreateRuleGroupRequest setRules(List<TrafficMirrorRule> rules) {
        this.rules = rules;
        return this;
    }

}
