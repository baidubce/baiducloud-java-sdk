package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMirrorSessionRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 流量镜像会话的名称，限制：大小写字母、数字，中文以及-_/.特殊字符，必须以字母、中文开头，长度1-65
    */
    private String name;

    /**
    * 流量镜像会话的描述，长度1-200
    */
    private String description;

    /**
    * 流量镜像会话源类型，取值：<br>**eip**：弹性公网IP<br>**nat**：增强型nat网关<br>**peerconn**：对等连接<br>**dcgw**：专线网关<br>**csn**：云智能网
    */
    private String sourceType;

    /**
    * 流量镜像会话源实例ID，取值：
    * <br>1、sourceType为eip时，sourceId为公网IP地址；<br>2、sourceType为nat时，sourceId为nat实例Id；<br>3、sourceType为peerconn时，sourceId为对等连接本端接口ID；<br>4、sourceType为dcgw时，sourceId为专线网关实例ID；<br>5、
    * sourceType为csn时，sourceId为云智能网绑定的VPC实例ID；
    */
    private String sourceId;

    /**
    * 流量镜像会话源所属实例ID，仅当sourceType为peerconn或csn时必填，取值：<br>1、sourceType为peerconn时，sourceRootId为对等连接实例ID；<br>2、sourceType为csn时，sourceRootId为云智能网实例ID
    */
    private String sourceRootId;

    /**
    * 流量镜像会话目的类型，目前仅支持取值“blb”
    */
    private String destType;

    /**
    * 流量镜像会话目的实例ID
    */
    private String destId;

    /**
    * 筛选条件ID
    */
    private String trafficMirrorRuleGroupId;

    /**
    * 指定VNI（VXLAN Network Identifier）来区分不同的镜像流量，取值范围1~16777215；如果未指定，将随机分配VNI
    */
    private Integer vni;

    /**
    * 数据包长度，镜像的每个数据包中的字节数，取值范围100~1500；如果未指定，将镜像整个数据包
    */
    private Integer packetLength;

    public String getClientToken() {
        return clientToken;
    }

    public CreateMirrorSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateMirrorSessionRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateMirrorSessionRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getSourceType() {
        return sourceType;
    }

    public CreateMirrorSessionRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public String getSourceId() {
        return sourceId;
    }

    public CreateMirrorSessionRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public String getSourceRootId() {
        return sourceRootId;
    }

    public CreateMirrorSessionRequest setSourceRootId(String sourceRootId) {
        this.sourceRootId = sourceRootId;
        return this;
    }

    public String getDestType() {
        return destType;
    }

    public CreateMirrorSessionRequest setDestType(String destType) {
        this.destType = destType;
        return this;
    }

    public String getDestId() {
        return destId;
    }

    public CreateMirrorSessionRequest setDestId(String destId) {
        this.destId = destId;
        return this;
    }

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public CreateMirrorSessionRequest setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public Integer getVni() {
        return vni;
    }

    public CreateMirrorSessionRequest setVni(Integer vni) {
        this.vni = vni;
        return this;
    }

    public Integer getPacketLength() {
        return packetLength;
    }

    public CreateMirrorSessionRequest setPacketLength(Integer packetLength) {
        this.packetLength = packetLength;
        return this;
    }

}
