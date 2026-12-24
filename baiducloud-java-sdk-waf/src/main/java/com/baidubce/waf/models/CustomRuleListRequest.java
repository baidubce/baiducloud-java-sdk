package com.baidubce.waf.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomRuleListRequest extends BaseBceRequest {

    /**
    * pageNo
    */
    private Integer pageNo;

    /**
    * pageSize
    */
    private Integer pageSize;

    /**
    * action
    */
    private String action;

    /**
    * wafSwitch
    */
    @JsonProperty("switch")
    private Integer wafSwitch;

    /**
    * subdomain
    */
    private List<String> subdomain;

    /**
    * ruleID
    */
    private String ruleID;

    /**
    * ruleName
    */
    private String ruleName;

    public Integer getPageNo() {
        return pageNo;
    }

    public CustomRuleListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public CustomRuleListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getAction() {
        return action;
    }

    public CustomRuleListRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public Integer getWafSwitch() {
        return wafSwitch;
    }

    public CustomRuleListRequest setWafSwitch(Integer wafSwitch) {
        this.wafSwitch = wafSwitch;
        return this;
    }

    public List<String> getSubdomain() {
        return subdomain;
    }

    public CustomRuleListRequest setSubdomain(List<String> subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public String getRuleID() {
        return ruleID;
    }

    public CustomRuleListRequest setRuleID(String ruleID) {
        this.ruleID = ruleID;
        return this;
    }

    public String getRuleName() {
        return ruleName;
    }

    public CustomRuleListRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }

}
