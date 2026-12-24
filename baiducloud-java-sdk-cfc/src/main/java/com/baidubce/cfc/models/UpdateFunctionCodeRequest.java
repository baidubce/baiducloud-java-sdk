package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateFunctionCodeRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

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

    /**
    * 是否在代码更新后发布一个新的编号版本。默认为 false。
    */
    @JsonProperty("Publish")
    private Boolean publish;

    /**
    * 当前服务端仍会执行更新。请勿使用此参数进行无写入的试运行。
    */
    @JsonProperty("DryRun")
    private Boolean dryRun;

    public String getFunctionName() {
        return functionName;
    }

    public UpdateFunctionCodeRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getZipFile() {
        return zipFile;
    }

    public UpdateFunctionCodeRequest setZipFile(String zipFile) {
        this.zipFile = zipFile;
        return this;
    }

    public String getBosBucket() {
        return bosBucket;
    }

    public UpdateFunctionCodeRequest setBosBucket(String bosBucket) {
        this.bosBucket = bosBucket;
        return this;
    }

    public String getBosObject() {
        return bosObject;
    }

    public UpdateFunctionCodeRequest setBosObject(String bosObject) {
        this.bosObject = bosObject;
        return this;
    }

    public Boolean getPublish() {
        return publish;
    }

    public UpdateFunctionCodeRequest setPublish(Boolean publish) {
        this.publish = publish;
        return this;
    }

    public Boolean getDryRun() {
        return dryRun;
    }

    public UpdateFunctionCodeRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

}
