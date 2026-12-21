package com.baidubce.agentworks.models;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ToolDef {
    /**
     * 工具名称。
     */
    private String name;

    /**
     * 工具描述。
     */
    private String description;

    /**
     * 工具入参的 JSON Schema，结构由 MCP 服务自己定义，平台原样透传。
     */
    private Map<String, Object> inputSchema;

    public ToolDef setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ToolDef setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ToolDef setInputSchema(Map<String, Object> inputSchema) {
        this.inputSchema = inputSchema;
        return this;
    }

    public Map<String, Object> getInputSchema() {
        return this.inputSchema;
    }

    @Override
    public String toString() {
        return "ToolDef{" + "name=" + name + "\n" + "description=" + description + "\n" + "inputSchema=" + inputSchema + "\n" + "}";
    }

}