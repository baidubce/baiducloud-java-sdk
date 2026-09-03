package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RelationConfiguration {
    /**
     * BOS 触发器订阅的资源
     */
    @JsonProperty("Resource")
    private String resource;

    /**
     * BOS 或 CDN 触发器状态，可取 enabled 或 disabled
     */
    @JsonProperty("Status")
    private String status;

    /**
     * 触发器事件类型。BOS 场景可以传入多个事件类型；CDN 场景传入一个事件类型
     */
    @JsonProperty("EventType")
    private List<String> eventType;

    /**
     * BOS 触发器名称
     */
    @JsonProperty("Name")
    private String name;

    /**
     * HTTP 触发器的 URL 路径
     */
    @JsonProperty("ResourcePath")
    private String resourcePath;

    /**
     * HTTP 触发器的方法，如 GET、HEAD
     */
    @JsonProperty("Method")
    private String method;

    /**
     * HTTP 触发器的身份验证类型，可取 anonymous 或 iam
     */
    @JsonProperty("AuthType")
    private String authType;

    /**
     * CDN 触发器的域名列表，事件类型为域名粒度时使用
     */
    @JsonProperty("Domains")
    private List<String> domains;

    /**
     * CDN 触发器的备注信息
     */
    @JsonProperty("Remark")
    private String remark;

    /**
     * Crontab 触发器关联的函数 BRN
     */
    @JsonProperty("Brn")
    private String brn;

    /**
     * Crontab 触发器是否启用，可取 Enabled 或 Disabled
     */
    @JsonProperty("Enabled")
    private String enabled;

    /**
     * Crontab 触发器的输入配置
     */
    @JsonProperty("Input")
    private String input;

    /**
     * Crontab 触发器的计划表达式
     */
    @JsonProperty("ScheduleExpression")
    private String scheduleExpression;

    public RelationConfiguration setResource(String resource) {
        this.resource = resource;
        return this;
    }

    public String getResource() {
        return this.resource;
    }

    public RelationConfiguration setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public RelationConfiguration setEventType(List<String> eventType) {
        this.eventType = eventType;
        return this;
    }

    public List<String> getEventType() {
        return this.eventType;
    }

    public RelationConfiguration setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public RelationConfiguration setResourcePath(String resourcePath) {
        this.resourcePath = resourcePath;
        return this;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public RelationConfiguration setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public RelationConfiguration setAuthType(String authType) {
        this.authType = authType;
        return this;
    }

    public String getAuthType() {
        return this.authType;
    }

    public RelationConfiguration setDomains(List<String> domains) {
        this.domains = domains;
        return this;
    }

    public List<String> getDomains() {
        return this.domains;
    }

    public RelationConfiguration setRemark(String remark) {
        this.remark = remark;
        return this;
    }

    public String getRemark() {
        return this.remark;
    }

    public RelationConfiguration setBrn(String brn) {
        this.brn = brn;
        return this;
    }

    public String getBrn() {
        return this.brn;
    }

    public RelationConfiguration setEnabled(String enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getEnabled() {
        return this.enabled;
    }

    public RelationConfiguration setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public RelationConfiguration setScheduleExpression(String scheduleExpression) {
        this.scheduleExpression = scheduleExpression;
        return this;
    }

    public String getScheduleExpression() {
        return this.scheduleExpression;
    }

    @Override
    public String toString() {
        return "RelationConfiguration{" + "resource=" + resource + "\n" + "status=" + status + "\n" + "eventType=" + eventType + "\n" + "name=" + name + "\n" + "resourcePath="
                + resourcePath + "\n" + "method=" + method + "\n" + "authType=" + authType + "\n" + "domains=" + domains + "\n" + "remark=" + remark + "\n" + "brn=" + brn + "\n"
                + "enabled=" + enabled + "\n" + "input=" + input + "\n" + "scheduleExpression=" + scheduleExpression + "\n" + "}";
    }

}