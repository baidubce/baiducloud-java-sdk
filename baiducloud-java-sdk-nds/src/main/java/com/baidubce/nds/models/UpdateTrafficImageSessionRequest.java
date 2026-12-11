package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTrafficImageSessionRequest extends BaseBceRequest {

    /**
    * trafficMirrorSessionId
    */
    @JsonIgnore
    private String trafficMirrorSessionId;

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
    * 流量镜像会话的名称，限制：大小写字母、数字，中文以及-_/.特殊字符，必须以字母、中文开头，长度1-65
    */
    private String name;

    /**
    * 流量镜像会话的描述，长度1-200
    */
    private String description;

    /**
    * 筛选条件ID
    */
    private String trafficMirrorRuleGroupId;

    /**
    * VXLAN Network Identifier，用来区分不同的镜像流量，取值范围1~16777215
    */
    private Integer vni;

    /**
    * 数据包长度，镜像的每个数据包中的字节数，取值范围0或者100~1500，0代表镜像这个会话
    */
    private Integer packetLength;

    public String getTrafficMirrorSessionId() {
        return trafficMirrorSessionId;
    }

    public UpdateTrafficImageSessionRequest setTrafficMirrorSessionId(String trafficMirrorSessionId) {
        this.trafficMirrorSessionId = trafficMirrorSessionId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public UpdateTrafficImageSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getAction() {
        return action;
    }

    public UpdateTrafficImageSessionRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateTrafficImageSessionRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateTrafficImageSessionRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public UpdateTrafficImageSessionRequest setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public Integer getVni() {
        return vni;
    }

    public UpdateTrafficImageSessionRequest setVni(Integer vni) {
        this.vni = vni;
        return this;
    }

    public Integer getPacketLength() {
        return packetLength;
    }

    public UpdateTrafficImageSessionRequest setPacketLength(Integer packetLength) {
        this.packetLength = packetLength;
        return this;
    }

}
