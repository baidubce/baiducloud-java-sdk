package com.baidubce.waf.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceListRequest extends BaseBceRequest {

    /**
    * domain
    */
    @JsonIgnore
    private String domain;

    /**
    * pageNo
    */
    @JsonIgnore
    private String pageNo;

    /**
    * pageSize
    */
    @JsonIgnore
    private String pageSize;

    /**
    * status
    */
    @JsonIgnore
    private Integer status;

    /**
    * instanceName
    */
    @JsonIgnore
    private String instanceName;

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * wafType
    */
    @JsonIgnore
    private String wafType;

    public String getDomain() {
        return domain;
    }

    public InstanceListRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }

    public String getPageNo() {
        return pageNo;
    }

    public InstanceListRequest setPageNo(String pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public String getPageSize() {
        return pageSize;
    }

    public InstanceListRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getStatus() {
        return status;
    }

    public InstanceListRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public InstanceListRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public InstanceListRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getWafType() {
        return wafType;
    }

    public InstanceListRequest setWafType(String wafType) {
        this.wafType = wafType;
        return this;
    }

}
