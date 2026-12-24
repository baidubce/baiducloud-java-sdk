package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CDSConfig {
    /**
     * 静态挂载（dynamic=false）时必填。CDS实例ID
     */
    private String instanceId;

    /**
     * 选填。CDS存储类型
     */
    private String storageType;

    /**
     * 动态挂载（dynamic=true）时必填，容量必须>0
     */
    private Integer capacity;

    /**
     * 选填。CDS源路径字段；当前OpenAPI转换层不透传也不返回该值，不能依赖此字段配置源路径。这是实现限制，修改文档不会使其生效
     */
    private String sourcePath;

    public CDSConfig setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public CDSConfig setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public CDSConfig setCapacity(Integer capacity) {
        this.capacity = capacity;
        return this;
    }

    public Integer getCapacity() {
        return this.capacity;
    }

    public CDSConfig setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
        return this;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    @Override
    public String toString() {
        return "CDSConfig{" + "instanceId=" + instanceId + "\n" + "storageType=" + storageType + "\n" + "capacity=" + capacity + "\n" + "sourcePath=" + sourcePath + "\n" + "}";
    }

}