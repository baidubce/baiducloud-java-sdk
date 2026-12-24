package com.baidubce.waf.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DomainListRequest extends BaseBceRequest {

    /**
    * pageNo
    */
    private Integer pageNo;

    /**
    * pageSize
    */
    private Integer pageSize;

    /**
    * wafType
    */
    private String wafType;

    /**
    * instanceName
    */
    private String instanceName;

    /**
    * instanceID
    */
    private String instanceID;

    /**
    * subdomain
    */
    private String subdomain;

    /**
    * 1=>开启 2=>关闭 0=>全部
    */
    private Integer defenseSwitch;

    /**
    * 1=>正常 2=>异常 3=>未配置
    */
    private Integer hcStatus;

    public Integer getPageNo() {
        return pageNo;
    }

    public DomainListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DomainListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getWafType() {
        return wafType;
    }

    public DomainListRequest setWafType(String wafType) {
        this.wafType = wafType;
        return this;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public DomainListRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceID() {
        return instanceID;
    }

    public DomainListRequest setInstanceID(String instanceID) {
        this.instanceID = instanceID;
        return this;
    }

    public String getSubdomain() {
        return subdomain;
    }

    public DomainListRequest setSubdomain(String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public Integer getDefenseSwitch() {
        return defenseSwitch;
    }

    public DomainListRequest setDefenseSwitch(Integer defenseSwitch) {
        this.defenseSwitch = defenseSwitch;
        return this;
    }

    public Integer getHcStatus() {
        return hcStatus;
    }

    public DomainListRequest setHcStatus(Integer hcStatus) {
        this.hcStatus = hcStatus;
        return this;
    }

}
