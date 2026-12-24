package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Code {
    /**
     * Base64 编码的 ZIP 代码包。使用此字段时省略 BosBucket 和 BosObject。
     */
    @JsonProperty("ZipFile")
    private String zipFile;

    /**
     * 存放代码包的 BOS 存储桶，与 BosObject 一起填写。
     */
    @JsonProperty("BosBucket")
    private String bosBucket;

    /**
     * 存储桶中 ZIP 代码包的对象键。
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
        return "Code{" + "zipFile=" + zipFile + "\n" + "bosBucket=" + bosBucket + "\n" + "bosObject=" + bosObject + "\n" + "}";
    }

}