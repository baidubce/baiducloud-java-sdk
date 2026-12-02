package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceStatusResponseV3 {
    /**
     * 主机 ID
     */
    private String instanceID;

    /**
     * 主机名
     */
    private String instanceName;

    /**
     * 主机 IP
     */
    private String ip;

    /**
     * 
     */
    private String status;

    /**
     * 采集器版本
     */
    private String agentVersion;

    /**
     * 主机创建时间。本接口不赋值，因 `omitempty` 不返回
     */
    private String creationDateTime;

    /**
     * 主机更新时间，RFC3339 格式。零值因 `omitempty` 不返回
     */
    private String updatedTime;

    /**
     * 是否可用于新配置。本接口固定返回 `false`
     */
    private Boolean isAvailableForNewConfig;

    /**
     * 主机所属主机组名称，多个组由服务端拼接成一个字符串。无主机组时为空串
     */
    private String groups;

    /**
     * 主机标签。本接口不赋值，因 `omitempty` 不返回
     */
    private List<Tag> tags;

    /**
     * 该主机在此任务上已采集的字节数。无指标时为 0
     */
    private Long bytesWritten;

    /**
     * 采集错误信息。无错误时为 `No errors`。`locale` 不是 `en`、`en-us`、`en_us` 时，能匹配到的错误会转换为中文
     */
    private String errors;

    public InstanceStatusResponseV3 setInstanceID(String instanceID) {
        this.instanceID = instanceID;
        return this;
    }

    public String getInstanceID() {
        return this.instanceID;
    }

    public InstanceStatusResponseV3 setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public InstanceStatusResponseV3 setIp(String ip) {
        this.ip = ip;
        return this;
    }

    public String getIp() {
        return this.ip;
    }

    public InstanceStatusResponseV3 setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public InstanceStatusResponseV3 setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }

    public String getAgentVersion() {
        return this.agentVersion;
    }

    public InstanceStatusResponseV3 setCreationDateTime(String creationDateTime) {
        this.creationDateTime = creationDateTime;
        return this;
    }

    public String getCreationDateTime() {
        return this.creationDateTime;
    }

    public InstanceStatusResponseV3 setUpdatedTime(String updatedTime) {
        this.updatedTime = updatedTime;
        return this;
    }

    public String getUpdatedTime() {
        return this.updatedTime;
    }

    public InstanceStatusResponseV3 setIsAvailableForNewConfig(Boolean isAvailableForNewConfig) {
        this.isAvailableForNewConfig = isAvailableForNewConfig;
        return this;
    }

    public Boolean getIsAvailableForNewConfig() {
        return this.isAvailableForNewConfig;
    }

    public InstanceStatusResponseV3 setGroups(String groups) {
        this.groups = groups;
        return this;
    }

    public String getGroups() {
        return this.groups;
    }

    public InstanceStatusResponseV3 setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public InstanceStatusResponseV3 setBytesWritten(Long bytesWritten) {
        this.bytesWritten = bytesWritten;
        return this;
    }

    public Long getBytesWritten() {
        return this.bytesWritten;
    }

    public InstanceStatusResponseV3 setErrors(String errors) {
        this.errors = errors;
        return this;
    }

    public String getErrors() {
        return this.errors;
    }

    @Override
    public String toString() {
        return "InstanceStatusResponseV3{" + "instanceID=" + instanceID + "\n" + "instanceName=" + instanceName + "\n" + "ip=" + ip + "\n" + "status=" + status + "\n"
                + "agentVersion=" + agentVersion + "\n" + "creationDateTime=" + creationDateTime + "\n" + "updatedTime=" + updatedTime + "\n" + "isAvailableForNewConfig="
                + isAvailableForNewConfig + "\n" + "groups=" + groups + "\n" + "tags=" + tags + "\n" + "bytesWritten=" + bytesWritten + "\n" + "errors=" + errors + "\n" + "}";
    }

}