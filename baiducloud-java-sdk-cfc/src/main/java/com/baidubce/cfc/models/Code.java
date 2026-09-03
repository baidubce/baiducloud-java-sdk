package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Code {
    /**
     * 您要发布的zip包的 base64-encoded 注意zip包压缩目录的内容，而不是目录本身
     */
    @JsonProperty("ZipFile")
    private String zipFile;

    /**
     * 是否直接发布版本
     */
    @JsonProperty("Publish")
    private Boolean publish;

    /**
     * 若要从bos上传代码，代码存储的Bos bucket
     */
    @JsonProperty("BosBucket")
    private String bosBucket;

    /**
     * 若要从bos上传代码，代码在bos中的object
     */
    @JsonProperty("BosObject")
    private String bosObject;

    public Code setZipFile(String zipFile) {
        this.zipFile = zipFile;
        return this;
    }

    public String getZipFile() {
        return this.zipFile;
    }

    public Code setPublish(Boolean publish) {
        this.publish = publish;
        return this;
    }

    public Boolean getPublish() {
        return this.publish;
    }

    public Code setBosBucket(String bosBucket) {
        this.bosBucket = bosBucket;
        return this;
    }

    public String getBosBucket() {
        return this.bosBucket;
    }

    public Code setBosObject(String bosObject) {
        this.bosObject = bosObject;
        return this;
    }

    public String getBosObject() {
        return this.bosObject;
    }

    @Override
    public String toString() {
        return "Code{" + "zipFile=" + zipFile + "\n" + "publish=" + publish + "\n" + "bosBucket=" + bosBucket + "\n" + "bosObject=" + bosObject + "\n" + "}";
    }

}