package com.baidubce.rds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceAbstract {
    /**
     * 
     */
    private String instanceId;

    /**
     * 
     */
    private String instanceName;

    /**
     * 
     */
    private String engine;

    /**
     * 
     */
    private String engineVersion;

    /**
     * 
     */
    private String characterSetName;

    /**
     * 
     */
    private Integer volumeCapacity;

    /**
     * 
     */
    private Double memoryCapacity;

    /**
     * 
     */
    private Double usedStorage;

    /**
     * 
     */
    private String instanceStatus;

    /**
     * 
     */
    private String instanceCreateTime;

    /**
     * 
     */
    private String instanceExpireTime;

    /**
     * 
     */
    private String instanceType;

    /**
     * 
     */
    private List<String> zoneNames;

    /**
     * 
     */
    private String paymentTiming;

    public InstanceAbstract setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public InstanceAbstract setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public InstanceAbstract setEngine(String engine) {
        this.engine = engine;
        return this;
    }

    public String getEngine() {
        return this.engine;
    }

    public InstanceAbstract setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getEngineVersion() {
        return this.engineVersion;
    }

    public InstanceAbstract setCharacterSetName(String characterSetName) {
        this.characterSetName = characterSetName;
        return this;
    }

    public String getCharacterSetName() {
        return this.characterSetName;
    }

    public InstanceAbstract setVolumeCapacity(Integer volumeCapacity) {
        this.volumeCapacity = volumeCapacity;
        return this;
    }

    public Integer getVolumeCapacity() {
        return this.volumeCapacity;
    }

    public InstanceAbstract setMemoryCapacity(Double memoryCapacity) {
        this.memoryCapacity = memoryCapacity;
        return this;
    }

    public Double getMemoryCapacity() {
        return this.memoryCapacity;
    }

    public InstanceAbstract setUsedStorage(Double usedStorage) {
        this.usedStorage = usedStorage;
        return this;
    }

    public Double getUsedStorage() {
        return this.usedStorage;
    }

    public InstanceAbstract setInstanceStatus(String instanceStatus) {
        this.instanceStatus = instanceStatus;
        return this;
    }

    public String getInstanceStatus() {
        return this.instanceStatus;
    }

    public InstanceAbstract setInstanceCreateTime(String instanceCreateTime) {
        this.instanceCreateTime = instanceCreateTime;
        return this;
    }

    public String getInstanceCreateTime() {
        return this.instanceCreateTime;
    }

    public InstanceAbstract setInstanceExpireTime(String instanceExpireTime) {
        this.instanceExpireTime = instanceExpireTime;
        return this;
    }

    public String getInstanceExpireTime() {
        return this.instanceExpireTime;
    }

    public InstanceAbstract setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    public String getInstanceType() {
        return this.instanceType;
    }

    public InstanceAbstract setZoneNames(List<String> zoneNames) {
        this.zoneNames = zoneNames;
        return this;
    }

    public List<String> getZoneNames() {
        return this.zoneNames;
    }

    public InstanceAbstract setPaymentTiming(String paymentTiming) {
        this.paymentTiming = paymentTiming;
        return this;
    }

    public String getPaymentTiming() {
        return this.paymentTiming;
    }

    @Override
    public String toString() {
        return "InstanceAbstract{" + "instanceId=" + instanceId + "\n" + "instanceName=" + instanceName + "\n" + "engine=" + engine + "\n" + "engineVersion=" + engineVersion
                + "\n" + "characterSetName=" + characterSetName + "\n" + "volumeCapacity=" + volumeCapacity + "\n" + "memoryCapacity=" + memoryCapacity + "\n" + "usedStorage="
                + usedStorage + "\n" + "instanceStatus=" + instanceStatus + "\n" + "instanceCreateTime=" + instanceCreateTime + "\n" + "instanceExpireTime=" + instanceExpireTime
                + "\n" + "instanceType=" + instanceType + "\n" + "zoneNames=" + zoneNames + "\n" + "paymentTiming=" + paymentTiming + "\n" + "}";
    }

}