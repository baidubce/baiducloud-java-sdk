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
    * 您要发布的zip包的 base64-encoded 注意zip包压缩目录的内容，而不是目录本身,你可以通过使用base64命令行工具获得base64编码后的代码包。
    */
    @JsonProperty("ZipFile")
    private String zipFile;

    /**
    * 如果选择从BOS更新代码，BosBucket名为Zip包所在的Bucket
    */
    @JsonProperty("BosBucket")
    private String bosBucket;

    /**
    * 如果选择从BOS更新代码，BosObject名为Zip包的名字
    */
    @JsonProperty("BosObject")
    private String bosObject;

    /**
    * 是否直接发布
    */
    @JsonProperty("Publish")
    private Boolean publish;

    /**
    * 这个布尔参数可用于测试您对CFC的请求，以更新CFC函数，并将一个版本作为原子操作发布。它将对你的代码进行所有必要的计算和验证，但是不会上传它或者发布一个版本。每次调用该操作时，所提供代码的CodeSha256散列值也将在响应中计算并返回。 暂未支持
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
