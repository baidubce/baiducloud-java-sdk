package com.baidubce.cloudflow.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSourceConfig {
    /**
     * 源端Provider，取值见 [SourceProvider](#sourceprovider) 枚举
     */
    private String provider;

    /**
     * 源端AccessKey（Base64+RSA加密）。HTTP Provider不需要
     */
    private String ak;

    /**
     * 源端SecretKey（Base64+RSA加密）。HTTP Provider不需要
     */
    private String sk;

    /**
     * 临时凭证的SessionToken
     */
    private String sessionToken;

    /**
     * 源端Endpoint
     */
    private String endpoint;

    /**
     * 源端Region
     */
    private String region;

    /**
     * 源端Bucket名称
     */
    private String bucket;

    /**
     * 文件列表URL数组，列表中每个文件包含待迁移对象名。只有一个文件列表时也可以直接传字符串
     */
    private List<String> listFileURL;

    /**
     * 对象列表在源端的存储前缀
     */
    private String objectListLocation;

    /**
     * Manifest文件URL
     */
    private String manifestURL;

    /**
     * 是否保留路径。0：不保留，1：保留
     */
    private Integer keepPath;

    public ListSourceConfig setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getProvider() {
        return this.provider;
    }

    public ListSourceConfig setAk(String ak) {
        this.ak = ak;
        return this;
    }

    public String getAk() {
        return this.ak;
    }

    public ListSourceConfig setSk(String sk) {
        this.sk = sk;
        return this;
    }

    public String getSk() {
        return this.sk;
    }

    public ListSourceConfig setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
        return this;
    }

    public String getSessionToken() {
        return this.sessionToken;
    }

    public ListSourceConfig setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public ListSourceConfig setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ListSourceConfig setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    public String getBucket() {
        return this.bucket;
    }

    public ListSourceConfig setListFileURL(List<String> listFileURL) {
        this.listFileURL = listFileURL;
        return this;
    }

    public List<String> getListFileURL() {
        return this.listFileURL;
    }

    public ListSourceConfig setObjectListLocation(String objectListLocation) {
        this.objectListLocation = objectListLocation;
        return this;
    }

    public String getObjectListLocation() {
        return this.objectListLocation;
    }

    public ListSourceConfig setManifestURL(String manifestURL) {
        this.manifestURL = manifestURL;
        return this;
    }

    public String getManifestURL() {
        return this.manifestURL;
    }

    public ListSourceConfig setKeepPath(Integer keepPath) {
        this.keepPath = keepPath;
        return this;
    }

    public Integer getKeepPath() {
        return this.keepPath;
    }

    @Override
    public String toString() {
        return "ListSourceConfig{" + "provider=" + provider + "\n" + "ak=" + ak + "\n" + "sk=" + sk + "\n" + "sessionToken=" + sessionToken + "\n" + "endpoint=" + endpoint + "\n"
                + "region=" + region + "\n" + "bucket=" + bucket + "\n" + "listFileURL=" + listFileURL + "\n" + "objectListLocation=" + objectListLocation + "\n" + "manifestURL="
                + manifestURL + "\n" + "keepPath=" + keepPath + "\n" + "}";
    }

}