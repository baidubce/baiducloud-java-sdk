package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgentDef {
    /**
     * metadata
     */
    private Metadata metadata;

    /**
     * spec
     */
    private Spec spec;

    public AgentDef setMetadata(Metadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public AgentDef setSpec(Spec spec) {
        this.spec = spec;
        return this;
    }

    public Spec getSpec() {
        return this.spec;
    }

    @Override
    public String toString() {
        return "AgentDef{" + "metadata=" + metadata + "\n" + "spec=" + spec + "\n" + "}";
    }

}