package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Spec {
    /**
     * 内核类型，可选值：opencode、codex。
     */
    private String harnessType;

    /**
     * 内核版本，不超过 64 字符，取值限于字母、数字、点、下划线和中划线。省略时使用平台默认版本，落库值始终是具体版本。若该内核在当前环境未配置默认版本，省略会返回 400 InvalidArgument。
     */
    private String harnessVersion;

    /**
     * model
     */
    private Model model;

    /**
     * 自定义系统提示词，支持 {{name}} 引用 Agent 名称。
     */
    private String systemPrompt;

    /**
     * 技能引用列表，格式见 Skills。省略或传空数组表示不配置技能。
     */
    private List<String> skills;

    /**
     * 
     */
    private String setupScript;

    /**
     * 声明式能力扩展，取值见 Capabilities。省略表示不声明任何扩展能力。
     */
    private List<String> capabilities;

    /**
     * limits
     */
    private Limits limits;

    /**
     * network
     */
    private Network network;

    /**
     * 绑定的长期记忆空间，结构见 MemorySpaceBinding。省略表示没有记忆。
     */
    private List<MemorySpaceBinding> memorySpaces;

    /**
     * 绑定的 MCP 资源 ID 列表（mcp- 前缀）。引用不存在或已禁用的 MCP 返回 400。
     */
    private List<String> mcpServers;

    /**
     * harnessConfig
     */
    private HarnessConfig harnessConfig;

    public Spec setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getHarnessType() {
        return this.harnessType;
    }

    public Spec setHarnessVersion(String harnessVersion) {
        this.harnessVersion = harnessVersion;
        return this;
    }

    public String getHarnessVersion() {
        return this.harnessVersion;
    }

    public Spec setModel(Model model) {
        this.model = model;
        return this;
    }

    public Model getModel() {
        return this.model;
    }

    public Spec setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }

    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public Spec setSkills(List<String> skills) {
        this.skills = skills;
        return this;
    }

    public List<String> getSkills() {
        return this.skills;
    }

    public Spec setSetupScript(String setupScript) {
        this.setupScript = setupScript;
        return this;
    }

    public String getSetupScript() {
        return this.setupScript;
    }

    public Spec setCapabilities(List<String> capabilities) {
        this.capabilities = capabilities;
        return this;
    }

    public List<String> getCapabilities() {
        return this.capabilities;
    }

    public Spec setLimits(Limits limits) {
        this.limits = limits;
        return this;
    }

    public Limits getLimits() {
        return this.limits;
    }

    public Spec setNetwork(Network network) {
        this.network = network;
        return this;
    }

    public Network getNetwork() {
        return this.network;
    }

    public Spec setMemorySpaces(List<MemorySpaceBinding> memorySpaces) {
        this.memorySpaces = memorySpaces;
        return this;
    }

    public List<MemorySpaceBinding> getMemorySpaces() {
        return this.memorySpaces;
    }

    public Spec setMcpServers(List<String> mcpServers) {
        this.mcpServers = mcpServers;
        return this;
    }

    public List<String> getMcpServers() {
        return this.mcpServers;
    }

    public Spec setHarnessConfig(HarnessConfig harnessConfig) {
        this.harnessConfig = harnessConfig;
        return this;
    }

    public HarnessConfig getHarnessConfig() {
        return this.harnessConfig;
    }

    @Override
    public String toString() {
        return "Spec{" + "harnessType=" + harnessType + "\n" + "harnessVersion=" + harnessVersion + "\n" + "model=" + model + "\n" + "systemPrompt=" + systemPrompt + "\n"
                + "skills=" + skills + "\n" + "setupScript=" + setupScript + "\n" + "capabilities=" + capabilities + "\n" + "limits=" + limits + "\n" + "network=" + network + "\n"
                + "memorySpaces=" + memorySpaces + "\n" + "mcpServers=" + mcpServers + "\n" + "harnessConfig=" + harnessConfig + "\n" + "}";
    }

}