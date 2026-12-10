package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAnalysisPathRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 路径名称，长度限制为1~65个字符
    */
    private String name;

    /**
    * 路径描述信息，长度限制为0~255个字符
    */
    private String description;

    /**
    * 源资源类型，取值：BCC、BBC、SUBNET、EIP、VPN_CONN、DC
    */
    private String sourceType;

    /**
    * 源资源所在区域<br/>（当资源类型为EIP或者DC时，sourceRegion可以为空）
    */
    private String sourceRegion;

    /**
    * 源资源所在VPC ID
    */
    private String sourceVpcId;

    /**
    * 源IP地址
    */
    private String sourceIp;

    /**
    * 源端口号
    */
    private Integer sourcePort;

    /**
    * 源资源ID<br/>（说明：当源资源类型选择EIP时，sourceId可以为空）
    */
    private String sourceId;

    /**
    * 目的资源类型，取值：BCC、EIP、VPN、DC、PrivateIP
    */
    private String destType;

    /**
    * 目的资源所在区域
    */
    private String destRegion;

    /**
    * 目的资源所在VPC ID
    */
    private String destVpcId;

    /**
    * 目的IP地址<br/>（说明：当目的资源类型为EIP或PrivateIP时，目的IP地址不能为空）
    */
    private String destIp;

    /**
    * 目的端口号
    */
    private Integer destPort;

    /**
    * 目的资源ID<br/>（说明：当目的资源类型为EIP或PrivateIP时，目的资源ID可以为空）
    */
    private String destId;

    /**
    * 协议类型，取值：TCP、UDP、ICMP
    */
    private String protocol;

    public String getClientToken() {
        return clientToken;
    }

    public CreateAnalysisPathRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateAnalysisPathRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateAnalysisPathRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getSourceType() {
        return sourceType;
    }

    public CreateAnalysisPathRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public String getSourceRegion() {
        return sourceRegion;
    }

    public CreateAnalysisPathRequest setSourceRegion(String sourceRegion) {
        this.sourceRegion = sourceRegion;
        return this;
    }

    public String getSourceVpcId() {
        return sourceVpcId;
    }

    public CreateAnalysisPathRequest setSourceVpcId(String sourceVpcId) {
        this.sourceVpcId = sourceVpcId;
        return this;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public CreateAnalysisPathRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }

    public Integer getSourcePort() {
        return sourcePort;
    }

    public CreateAnalysisPathRequest setSourcePort(Integer sourcePort) {
        this.sourcePort = sourcePort;
        return this;
    }

    public String getSourceId() {
        return sourceId;
    }

    public CreateAnalysisPathRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public String getDestType() {
        return destType;
    }

    public CreateAnalysisPathRequest setDestType(String destType) {
        this.destType = destType;
        return this;
    }

    public String getDestRegion() {
        return destRegion;
    }

    public CreateAnalysisPathRequest setDestRegion(String destRegion) {
        this.destRegion = destRegion;
        return this;
    }

    public String getDestVpcId() {
        return destVpcId;
    }

    public CreateAnalysisPathRequest setDestVpcId(String destVpcId) {
        this.destVpcId = destVpcId;
        return this;
    }

    public String getDestIp() {
        return destIp;
    }

    public CreateAnalysisPathRequest setDestIp(String destIp) {
        this.destIp = destIp;
        return this;
    }

    public Integer getDestPort() {
        return destPort;
    }

    public CreateAnalysisPathRequest setDestPort(Integer destPort) {
        this.destPort = destPort;
        return this;
    }

    public String getDestId() {
        return destId;
    }

    public CreateAnalysisPathRequest setDestId(String destId) {
        this.destId = destId;
        return this;
    }

    public String getProtocol() {
        return protocol;
    }

    public CreateAnalysisPathRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

}
