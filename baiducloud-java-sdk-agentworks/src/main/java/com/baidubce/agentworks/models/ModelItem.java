package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModelItem {
    /**
     * 模型标识，写入 spec.model.modelId 的值。
     */
    private String modelId;

    /**
     * 模型名称。
     */
    private String modelName;

    /**
     * 展示名。
     */
    private String displayName;

    /**
     * 来源：STARPOINT 或 CUSTOM_ENDPOINT。
     */
    private String source;

    /**
     * 调用地址。星点模型为「平台预置」，自建模型为 baseURL。
     */
    private String address;

    /**
     * 上下文窗口展示串，如 128K。
     */
    private String contextWindow;

    /**
     * 最大输出展示串，如 16K。
     */
    private String maxOutput;

    /**
     * 连通性：NONE、OK、AUTH_FAILED、TIMEOUT、UNREACHABLE。
     */
    private String connectivity;

    /**
     * apiKey 末 4 位，仅自建模型返回。
     */
    private String keyHint;

    /**
     * 当前引用该模型的 Agent 数。
     */
    private Long referencedAgentCount;

    /**
     * 是否可编辑，星点模型恒为 false。
     */
    private Boolean editable;

    /**
     * 是否为默认模型。
     */
    private Boolean isDefault;

    /**
     * 自建模型的资源 ID（ms- 前缀），星点模型为空。
     */
    private String serviceId;

    /**
     * 运行期传给下游的 model 参数，仅自建模型返回。
     */
    private String downstreamModelId;

    /**
     * 上下文窗口 token 精确值，仅自建模型返回。
     */
    private Integer contextWindowValue;

    /**
     * 最大输出 token 精确值，仅自建模型返回。
     */
    private Integer maxOutputValue;

    /**
     * 更新时间，RFC3339 UTC。
     */
    private String updateTime;

    public ModelItem setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }

    public String getModelId() {
        return this.modelId;
    }

    public ModelItem setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getModelName() {
        return this.modelName;
    }

    public ModelItem setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public ModelItem setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public ModelItem setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getAddress() {
        return this.address;
    }

    public ModelItem setContextWindow(String contextWindow) {
        this.contextWindow = contextWindow;
        return this;
    }

    public String getContextWindow() {
        return this.contextWindow;
    }

    public ModelItem setMaxOutput(String maxOutput) {
        this.maxOutput = maxOutput;
        return this;
    }

    public String getMaxOutput() {
        return this.maxOutput;
    }

    public ModelItem setConnectivity(String connectivity) {
        this.connectivity = connectivity;
        return this;
    }

    public String getConnectivity() {
        return this.connectivity;
    }

    public ModelItem setKeyHint(String keyHint) {
        this.keyHint = keyHint;
        return this;
    }

    public String getKeyHint() {
        return this.keyHint;
    }

    public ModelItem setReferencedAgentCount(Long referencedAgentCount) {
        this.referencedAgentCount = referencedAgentCount;
        return this;
    }

    public Long getReferencedAgentCount() {
        return this.referencedAgentCount;
    }

    public ModelItem setEditable(Boolean editable) {
        this.editable = editable;
        return this;
    }

    public Boolean getEditable() {
        return this.editable;
    }

    public ModelItem setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public ModelItem setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public ModelItem setDownstreamModelId(String downstreamModelId) {
        this.downstreamModelId = downstreamModelId;
        return this;
    }

    public String getDownstreamModelId() {
        return this.downstreamModelId;
    }

    public ModelItem setContextWindowValue(Integer contextWindowValue) {
        this.contextWindowValue = contextWindowValue;
        return this;
    }

    public Integer getContextWindowValue() {
        return this.contextWindowValue;
    }

    public ModelItem setMaxOutputValue(Integer maxOutputValue) {
        this.maxOutputValue = maxOutputValue;
        return this;
    }

    public Integer getMaxOutputValue() {
        return this.maxOutputValue;
    }

    public ModelItem setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    @Override
    public String toString() {
        return "ModelItem{" + "modelId=" + modelId + "\n" + "modelName=" + modelName + "\n" + "displayName=" + displayName + "\n" + "source=" + source + "\n" + "address="
                + address + "\n" + "contextWindow=" + contextWindow + "\n" + "maxOutput=" + maxOutput + "\n" + "connectivity=" + connectivity + "\n" + "keyHint=" + keyHint + "\n"
                + "referencedAgentCount=" + referencedAgentCount + "\n" + "editable=" + editable + "\n" + "isDefault=" + isDefault + "\n" + "serviceId=" + serviceId + "\n"
                + "downstreamModelId=" + downstreamModelId + "\n" + "contextWindowValue=" + contextWindowValue + "\n" + "maxOutputValue=" + maxOutputValue + "\n" + "updateTime="
                + updateTime + "\n" + "}";
    }

}