package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateDiagnoseRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 待诊断的实例ID
    */
    private String resourceInstanceId;

    /**
    * 资源类型，取值范围：csn（云智能网）、eip（弹性公网IP）、nat（NAT网关）、etChannel（专线通道）、vpn（VPN网关）、peerconn（对等连接）
    */
    private String resourceType;

    /**
    * 资源所属地域，取值范围：global（全局）、bj（北京）、gz（广州）、su（苏州）、fsh（上海）、hkg（香港）、bd（保定）、fwh（武汉）、nj（南京）、yq（阳泉）、cd（成都）<br/>（当资源类型取csn时，资源所属地域只能填global）
    */
    private String resourceRegion;

    /**
    * 诊断任务描述信息，长度不超过256个字符
    */
    private String description;

    public String getClientToken() {
        return clientToken;
    }

    public CreateDiagnoseRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getResourceInstanceId() {
        return resourceInstanceId;
    }

    public CreateDiagnoseRequest setResourceInstanceId(String resourceInstanceId) {
        this.resourceInstanceId = resourceInstanceId;
        return this;
    }

    public String getResourceType() {
        return resourceType;
    }

    public CreateDiagnoseRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public String getResourceRegion() {
        return resourceRegion;
    }

    public CreateDiagnoseRequest setResourceRegion(String resourceRegion) {
        this.resourceRegion = resourceRegion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateDiagnoseRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
