package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DestinationConfigInfo {
    /**
     * 目标端Provider
     */
    private String provider;

    /**
     * 目标端Bucket
     */
    private String bucket;

    /**
     * 目标端前缀
     */
    private String prefix;

    /**
     * 目标端Region
     */
    private String region;

    /**
     * 目标端Endpoint
     */
    private String endpoint;

    /**
     * 目标端ACL
     */
    private String acl;

    /**
     * 目标端存储类型
     */
    private String storageClass;

    /**
     * 保存路径类型，取值见 [RenameMode](#renamemode) 枚举。始终返回具体值，不返回空串（存量任务的物化规则见[获取迁移任务详情](get_migration_task.md)）
     */
    private String renameMode;

    public DestinationConfigInfo setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getProvider() {
        return this.provider;
    }

    public DestinationConfigInfo setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    public String getBucket() {
        return this.bucket;
    }

    public DestinationConfigInfo setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public DestinationConfigInfo setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public DestinationConfigInfo setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public DestinationConfigInfo setAcl(String acl) {
        this.acl = acl;
        return this;
    }

    public String getAcl() {
        return this.acl;
    }

    public DestinationConfigInfo setStorageClass(String storageClass) {
        this.storageClass = storageClass;
        return this;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public DestinationConfigInfo setRenameMode(String renameMode) {
        this.renameMode = renameMode;
        return this;
    }

    public String getRenameMode() {
        return this.renameMode;
    }

    @Override
    public String toString() {
        return "DestinationConfigInfo{" + "provider=" + provider + "\n" + "bucket=" + bucket + "\n" + "prefix=" + prefix + "\n" + "region=" + region + "\n" + "endpoint="
                + endpoint + "\n" + "acl=" + acl + "\n" + "storageClass=" + storageClass + "\n" + "renameMode=" + renameMode + "\n" + "}";
    }

}