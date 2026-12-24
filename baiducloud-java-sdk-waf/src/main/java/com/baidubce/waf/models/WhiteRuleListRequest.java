package com.baidubce.waf.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WhiteRuleListRequest extends BaseBceRequest {

    /**
    * pageNo
    */
    private Integer pageNo;

    /**
    * pageSize
    */
    private Integer pageSize;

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

    public WhiteRuleListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public WhiteRuleListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getWafSwitch() {
        return wafSwitch;
    }

    public WhiteRuleListRequest setWafSwitch(Integer wafSwitch) {
        this.wafSwitch = wafSwitch;
        return this;
    }

    public List<String> getSubdomain() {
        return subdomain;
    }

    public WhiteRuleListRequest setSubdomain(List<String> subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public String getRuleID() {
        return ruleID;
    }

    public WhiteRuleListRequest setRuleID(String ruleID) {
        this.ruleID = ruleID;
        return this;
    }

    public String getRuleName() {
        return ruleName;
    }

    public WhiteRuleListRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }

}
