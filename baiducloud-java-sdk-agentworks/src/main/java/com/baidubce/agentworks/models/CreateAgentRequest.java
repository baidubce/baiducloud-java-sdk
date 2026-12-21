package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAgentRequest extends BaseBceRequest {

    /**
    * metadata
    */
    private Metadata metadata;

    /**
    * spec
    */
    private Spec spec;

    public Metadata getMetadata() {
        return metadata;
    }

    public CreateAgentRequest setMetadata(Metadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public Spec getSpec() {
        return spec;
    }

    public CreateAgentRequest setSpec(Spec spec) {
        this.spec = spec;
        return this;
    }

}
