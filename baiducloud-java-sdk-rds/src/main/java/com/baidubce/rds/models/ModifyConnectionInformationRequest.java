package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyConnectionInformationRequest extends BaseBceRequest {

    /**
    * sourceAppId
    */
    @JsonIgnore
    private String sourceAppId;

    /**
    * roGroupId
    */
    @JsonIgnore
    private String roGroupId;

    /**
    * 只读组名称
    */
    private String roGroupName;

    /**
    * endpoint
    */
    private InstanceDict endpoint;

    /**
    * 组内最少保留实例数目，取值为0~5之间的整数。默认为1
    */
    private Integer leastAppAmount;

    /**
    * 延迟阈值，取值为大于等于0的整数。默认为10
    */
    private Integer delayThreshold;

    /**
    * 端口范围：1024 - 65535
    */
    private Integer port;

    /**
    * 内网IP
    */
    private String vnetIp;

    /**
    * 外网IP
    */
    private String inetIp;

    /**
    * address由小写字母、数字或者-组成， 以小写字母开头，长度在3-30之间；不包含后缀
    */
    private String address;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public ModifyConnectionInformationRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getRoGroupId() {
        return roGroupId;
    }

    public ModifyConnectionInformationRequest setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public String getRoGroupName() {
        return roGroupName;
    }

    public ModifyConnectionInformationRequest setRoGroupName(String roGroupName) {
        this.roGroupName = roGroupName;
        return this;
    }

    public InstanceDict getEndpoint() {
        return endpoint;
    }

    public ModifyConnectionInformationRequest setEndpoint(InstanceDict endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public Integer getLeastAppAmount() {
        return leastAppAmount;
    }

    public ModifyConnectionInformationRequest setLeastAppAmount(Integer leastAppAmount) {
        this.leastAppAmount = leastAppAmount;
        return this;
    }

    public Integer getDelayThreshold() {
        return delayThreshold;
    }

    public ModifyConnectionInformationRequest setDelayThreshold(Integer delayThreshold) {
        this.delayThreshold = delayThreshold;
        return this;
    }

    public Integer getPort() {
        return port;
    }

    public ModifyConnectionInformationRequest setPort(Integer port) {
        this.port = port;
        return this;
    }

    public String getVnetIp() {
        return vnetIp;
    }

    public ModifyConnectionInformationRequest setVnetIp(String vnetIp) {
        this.vnetIp = vnetIp;
        return this;
    }

    public String getInetIp() {
        return inetIp;
    }

    public ModifyConnectionInformationRequest setInetIp(String inetIp) {
        this.inetIp = inetIp;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public ModifyConnectionInformationRequest setAddress(String address) {
        this.address = address;
        return this;
    }

}
