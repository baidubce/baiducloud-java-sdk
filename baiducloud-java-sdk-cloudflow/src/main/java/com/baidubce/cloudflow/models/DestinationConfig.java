package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DestinationConfig {
    /**
     * 目标端AccessKey（Base64+RSA加密）。FILESYSTEM/APAAS Provider不需要
     */
    private String ak;

    /**
     * 目标端SecretKey（Base64+RSA加密）。FILESYSTEM/APAAS Provider不需要
     */
    private String sk;

    /**
     * 临时凭证的SessionToken
     */
    private String sessionToken;

    /**
     * 目标端Bucket名称。FILESYSTEM Provider不需要
     */
    private String bucket;

    /**
     * 
     */
    private String prefix;

    /**
     * 目标端Region。BOS 目标端使用公有云标准域名时可以不传，见下文「目标端 Region」
     */
    private String region;

    /**
     * 目标端ACL，取值见 [ACL](#acl) 枚举。FILESYSTEM/APAAS Provider忽略
     */
    private String acl;

    /**
     * 目标端存储类型，取值见 [StorageClass](#storageclass) 枚举。FILESYSTEM/APAAS Provider忽略
     */
    private String storageClass;

    /**
     * 目标端Endpoint。FILESYSTEM Provider不需要
     */
    private String endpoint;

    /**
     * 目标端Provider，取值见 [DestinationProvider](#destinationprovider) 枚举
     */
    private String provider;

    /**
     * 保存路径类型，取值见 [RenameMode](#renamemode) 枚举。不填按追加处理
     */
    private String renameMode;

    /**
     * APAAS应用ID（仅APAAS Provider使用），映射到 bucket
     */
    private String appID;

    /**
     * APAAS空间令牌（仅APAAS Provider使用）
     */
    private String spaceToken;

    public DestinationConfig setAk(String ak) {
        this.ak = ak;
        return this;
    }

    public String getAk() {
        return this.ak;
    }

    public DestinationConfig setSk(String sk) {
        this.sk = sk;
        return this;
    }

    public String getSk() {
        return this.sk;
    }

    public DestinationConfig setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
        return this;
    }

    public String getSessionToken() {
        return this.sessionToken;
    }

    public DestinationConfig setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    public String getBucket() {
        return this.bucket;
    }

    public DestinationConfig setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public DestinationConfig setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public DestinationConfig setAcl(String acl) {
        this.acl = acl;
        return this;
    }

    public String getAcl() {
        return this.acl;
    }

    public DestinationConfig setStorageClass(String storageClass) {
        this.storageClass = storageClass;
        return this;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public DestinationConfig setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public DestinationConfig setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getProvider() {
        return this.provider;
    }

    public DestinationConfig setRenameMode(String renameMode) {
        this.renameMode = renameMode;
        return this;
    }

    public String getRenameMode() {
        return this.renameMode;
    }

    public DestinationConfig setAppID(String appID) {
        this.appID = appID;
        return this;
    }

    public String getAppID() {
        return this.appID;
    }

    public DestinationConfig setSpaceToken(String spaceToken) {
        this.spaceToken = spaceToken;
        return this;
    }

    public String getSpaceToken() {
        return this.spaceToken;
    }

    @Override
    public String toString() {
        return "DestinationConfig{" + "ak=" + ak + "\n" + "sk=" + sk + "\n" + "sessionToken=" + sessionToken + "\n" + "bucket=" + bucket + "\n" + "prefix=" + prefix + "\n"
                + "region=" + region + "\n" + "acl=" + acl + "\n" + "storageClass=" + storageClass + "\n" + "endpoint=" + endpoint + "\n" + "provider=" + provider + "\n"
                + "renameMode=" + renameMode + "\n" + "appID=" + appID + "\n" + "spaceToken=" + spaceToken + "\n" + "}";
    }

}