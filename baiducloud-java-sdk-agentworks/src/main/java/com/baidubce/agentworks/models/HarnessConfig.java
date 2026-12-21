package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HarnessConfig {
    /**
     * tools
     */
    private ToolsConfig tools;

    public HarnessConfig setTools(ToolsConfig tools) {
        this.tools = tools;
        return this;
    }

    public ToolsConfig getTools() {
        return this.tools;
    }

    @Override
    public String toString() {
        return "HarnessConfig{" + "tools=" + tools + "\n" + "}";
    }

}