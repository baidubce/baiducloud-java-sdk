package com.baidubce.cloudflow.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SourceConfig {
    /**
     * 源端Provider，取值见 [SourceProvider](#sourceprovider) 枚举
     */
    private String provider;

    /**
     * 源端AccessKey（Base64+RSA加密）。HTTP/BOSSHARE/FILESYSTEM/APAAS Provider不需要
     */
    private String ak;

    /**
     * 源端SecretKey（Base64+RSA加密）。HTTP/BOSSHARE/FILESYSTEM/APAAS Provider不需要
     */
    private String sk;

    /**
     * 临时凭证的SessionToken
     */
    private String sessionToken;

    /**
     * 源端Endpoint。HTTP/BOSSHARE/FILESYSTEM Provider不需要
     */
    private String endpoint;

    /**
     * 源端Region
     */
    private String region;

    /**
     * 源端Bucket名称。HTTP/BOSSHARE Provider不需要
     */
    private String bucket;

    /**
     * 源端前缀列表，只迁移匹配前缀的对象。只有一个前缀时也可以直接传字符串
     */
    private List<String> prefixes;

    /**
     * 对象最早修改时间过滤（Unix时间戳，秒）。需与 objectEndTime 同时提供且小于它；不启用则两者都不传
     */
    private Integer objectBeginTime;

    /**
     * 对象最晚修改时间过滤（Unix时间戳，秒）。需与 objectBeginTime 同时提供；不启用则两者都不传
     */
    private Integer objectEndTime;

    /**
     * URL列表（仅HTTP Provider使用）
     */
    private String urlList;

    /**
     * 是否保留路径。0：不保留，1：保留
     */
    private Integer keepPath;

    /**
     * BOS分享提取码（仅BOSSHARE Provider使用）
     */
    private String shareCode;

    /**
     * BOS分享链接（仅BOSSHARE Provider使用）
     */
    private String shareLink;

    /**
     * APAAS应用ID（仅APAAS Provider使用），映射到 bucket
     */
    private String appID;

    /**
     * APAAS空间令牌（仅APAAS Provider使用）
     */
    private String spaceToken;

    public SourceConfig setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getProvider() {
        return this.provider;
    }

    public SourceConfig setAk(String ak) {
        this.ak = ak;
        return this;
    }

    public String getAk() {
        return this.ak;
    }

    public SourceConfig setSk(String sk) {
        this.sk = sk;
        return this;
    }

    public String getSk() {
        return this.sk;
    }

    public SourceConfig setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
        return this;
    }

    public String getSessionToken() {
        return this.sessionToken;
    }

    public SourceConfig setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public SourceConfig setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public SourceConfig setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    public String getBucket() {
        return this.bucket;
    }

    public SourceConfig setPrefixes(List<String> prefixes) {
        this.prefixes = prefixes;
        return this;
    }

    public List<String> getPrefixes() {
        return this.prefixes;
    }

    public SourceConfig setObjectBeginTime(Integer objectBeginTime) {
        this.objectBeginTime = objectBeginTime;
        return this;
    }

    public Integer getObjectBeginTime() {
        return this.objectBeginTime;
    }

    public SourceConfig setObjectEndTime(Integer objectEndTime) {
        this.objectEndTime = objectEndTime;
        return this;
    }

    public Integer getObjectEndTime() {
        return this.objectEndTime;
    }

    public SourceConfig setUrlList(String urlList) {
        this.urlList = urlList;
        return this;
    }

    public String getUrlList() {
        return this.urlList;
    }

    public SourceConfig setKeepPath(Integer keepPath) {
        this.keepPath = keepPath;
        return this;
    }

    public Integer getKeepPath() {
        return this.keepPath;
    }

    public SourceConfig setShareCode(String shareCode) {
        this.shareCode = shareCode;
        return this;
    }

    public String getShareCode() {
        return this.shareCode;
    }

    public SourceConfig setShareLink(String shareLink) {
        this.shareLink = shareLink;
        return this;
    }

    public String getShareLink() {
        return this.shareLink;
    }

    public SourceConfig setAppID(String appID) {
        this.appID = appID;
        return this;
    }

    public String getAppID() {
        return this.appID;
    }

    public SourceConfig setSpaceToken(String spaceToken) {
        this.spaceToken = spaceToken;
        return this;
    }

    public String getSpaceToken() {
        return this.spaceToken;
    }

    @Override
    public String toString() {
        return "SourceConfig{" + "provider=" + provider + "\n" + "ak=" + ak + "\n" + "sk=" + sk + "\n" + "sessionToken=" + sessionToken + "\n" + "endpoint=" + endpoint + "\n"
                + "region=" + region + "\n" + "bucket=" + bucket + "\n" + "prefixes=" + prefixes + "\n" + "objectBeginTime=" + objectBeginTime + "\n" + "objectEndTime="
                + objectEndTime + "\n" + "urlList=" + urlList + "\n" + "keepPath=" + keepPath + "\n" + "shareCode=" + shareCode + "\n" + "shareLink=" + shareLink + "\n" + "appID="
                + appID + "\n" + "spaceToken=" + spaceToken + "\n" + "}";
    }

}