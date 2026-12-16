package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Array {
    /**
     * 
     */
    private String name;

    /**
     * 
     */
    private String value;

    /**
     * 应用记录 ID。
     */
    private String uuid;

    /**
     * 实例名称。
     */
    private String instanceName;

    /**
     * 实例 ID。
     */
    private String instanceId;

    /**
     * 实例 UUID。
     */
    private String instanceUuid;

    /**
     * 实例所在地域。
     */
    private String region;

    /**
     * 实例所在可用区。
     */
    private String zone;

    /**
     * 应用状态。取值：`applying`：应用中；`success`：成功；`failed`：失败。
     */
    private String status;

    /**
     * 应用记录创建时间。
     */
    private String createTime;

    /**
     * 参数模板实际生效时间。状态为 `applying` 时为空。
     */
    private String applyTime;

    /**
     * 实例是否已删除。
     */
    private Boolean deleted;

    /**
     * 
     */
    private String defaultValue;

    /**
     * 
     */
    private String candidates;

    /**
     * 
     */
    private Boolean needRestart;

    /**
     * 
     */
    private Boolean modifiable;

    /**
     * 
     */
    private String descriptionChinese;

    /**
     * 
     */
    private String descriptionEnglish;

    public Array setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Array setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public Array setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public String getUuid() {
        return this.uuid;
    }

    public Array setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public Array setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public Array setInstanceUuid(String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }

    public String getInstanceUuid() {
        return this.instanceUuid;
    }

    public Array setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public Array setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getZone() {
        return this.zone;
    }

    public Array setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public Array setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public Array setApplyTime(String applyTime) {
        this.applyTime = applyTime;
        return this;
    }

    public String getApplyTime() {
        return this.applyTime;
    }

    public Array setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public Boolean getDeleted() {
        return this.deleted;
    }

    public Array setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public Array setCandidates(String candidates) {
        this.candidates = candidates;
        return this;
    }

    public String getCandidates() {
        return this.candidates;
    }

    public Array setNeedRestart(Boolean needRestart) {
        this.needRestart = needRestart;
        return this;
    }

    public Boolean getNeedRestart() {
        return this.needRestart;
    }

    public Array setModifiable(Boolean modifiable) {
        this.modifiable = modifiable;
        return this;
    }

    public Boolean getModifiable() {
        return this.modifiable;
    }

    public Array setDescriptionChinese(String descriptionChinese) {
        this.descriptionChinese = descriptionChinese;
        return this;
    }

    public String getDescriptionChinese() {
        return this.descriptionChinese;
    }

    public Array setDescriptionEnglish(String descriptionEnglish) {
        this.descriptionEnglish = descriptionEnglish;
        return this;
    }

    public String getDescriptionEnglish() {
        return this.descriptionEnglish;
    }

    @Override
    public String toString() {
        return "Array{" + "name=" + name + "\n" + "value=" + value + "\n" + "uuid=" + uuid + "\n" + "instanceName=" + instanceName + "\n" + "instanceId=" + instanceId + "\n"
                + "instanceUuid=" + instanceUuid + "\n" + "region=" + region + "\n" + "zone=" + zone + "\n" + "status=" + status + "\n" + "createTime=" + createTime + "\n"
                + "applyTime=" + applyTime + "\n" + "deleted=" + deleted + "\n" + "defaultValue=" + defaultValue + "\n" + "candidates=" + candidates + "\n" + "needRestart="
                + needRestart + "\n" + "modifiable=" + modifiable + "\n" + "descriptionChinese=" + descriptionChinese + "\n" + "descriptionEnglish=" + descriptionEnglish + "\n"
                + "}";
    }

}