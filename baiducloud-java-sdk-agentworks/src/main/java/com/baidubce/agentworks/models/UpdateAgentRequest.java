package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAgentRequest extends BaseBceRequest {

    /**
    * 可选定位断言（ag- 前缀），与 metadata.name 合取。同时提供时二者必须指向同一条定义，对不上返回 404；按 agentId 能找到但 metadata.name 与当前不一致时返回 400 InvalidArgument，details[].field 为 metadata.name。
    */
    private String agentId;

    /**
    * metadata
    */
    private Metadata metadata;

    /**
    * spec
    */
    private Spec spec;

    public String getAgentId() {
        return agentId;
    }

    public UpdateAgentRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public Metadata getMetadata() {
        return metadata;
    }

    public UpdateAgentRequest setMetadata(Metadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public Spec getSpec() {
        return spec;
    }

    public UpdateAgentRequest setSpec(Spec spec) {
        this.spec = spec;
        return this;
    }

}
