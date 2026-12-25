package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SourceConfigInfo {
    /**
     * 源端Provider
     */
    private String provider;

    /**
     * 源端Endpoint
     */
    private String endpoint;

    /**
     * 源端Region
     */
    private String region;

    /**
     * 源端Bucket
     */
    private String bucket;

    /**
     * 源端前缀
     */
    private String prefix;

    /**
     * 对象最早修改时间（Unix时间戳，秒）
     */
    private Integer objectBeginTime;

    /**
     * 对象最晚修改时间（Unix时间戳，秒）
     */
    private Integer objectEndTime;

    /**
     * URL列表（HTTP Provider）
     */
    private String urlList;

    /**
     * 是否保留路径
     */
    private Integer keepPath;

    public SourceConfigInfo setProvider(String provider) {
        this.provider = provider;
        return this;
    }

    public String getProvider() {
        return this.provider;
    }

    public SourceConfigInfo setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public SourceConfigInfo setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public SourceConfigInfo setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }

    public String getBucket() {
        return this.bucket;
    }

    public SourceConfigInfo setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public SourceConfigInfo setObjectBeginTime(Integer objectBeginTime) {
        this.objectBeginTime = objectBeginTime;
        return this;
    }

    public Integer getObjectBeginTime() {
        return this.objectBeginTime;
    }

    public SourceConfigInfo setObjectEndTime(Integer objectEndTime) {
        this.objectEndTime = objectEndTime;
        return this;
    }

    public Integer getObjectEndTime() {
        return this.objectEndTime;
    }

    public SourceConfigInfo setUrlList(String urlList) {
        this.urlList = urlList;
        return this;
    }

    public String getUrlList() {
        return this.urlList;
    }

    public SourceConfigInfo setKeepPath(Integer keepPath) {
        this.keepPath = keepPath;
        return this;
    }

    public Integer getKeepPath() {
        return this.keepPath;
    }

    @Override
    public String toString() {
        return "SourceConfigInfo{" + "provider=" + provider + "\n" + "endpoint=" + endpoint + "\n" + "region=" + region + "\n" + "bucket=" + bucket + "\n" + "prefix=" + prefix
                + "\n" + "objectBeginTime=" + objectBeginTime + "\n" + "objectEndTime=" + objectEndTime + "\n" + "urlList=" + urlList + "\n" + "keepPath=" + keepPath + "\n" + "}";
    }

}