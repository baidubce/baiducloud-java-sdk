package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.baidubce.util.JsonUtils;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSecretRequest extends BaseBceRequest {

    /**
     * 凭据名称；请求字段拼写确为 {@code SecreteName}。按类型使用 {@code /kms/general/}、{@code /kms/rds/} 或 {@code /kms/bcc/} 前缀。前缀后为 1–128 个字符，以字母开头，可包含大小写字母、数字和 {@code -}、{@code _}、{@code /}、{@code .}。
     */
    @JsonProperty("SecreteName")
    private String secreteName;

    /**
     * {@code Generic}、{@code RDS} 或 {@code BCC}。官网称 {@code Generic} 为默认类型，但 CLI schema 标为必填且不补默认值。
     */
    @JsonProperty("SecretType")
    private String secretType;

    /**
     * 通用凭据值。RDS 和 BCC 凭据使用对应结构序列化后的 JSON 字符串。
     */
    @JsonProperty("SecretData")
    private String secretData;

    /**
     * 用于加密凭据的 KMS 密钥 ID。
     */
    @JsonProperty("KmsKeyId")
    private String kmsKeyId;

    /**
     * 托管 RDS 凭据关联的实例 ID。
     */
    @JsonProperty("RdsInstanceId")
    private String rdsInstanceId;

    /**
     * 托管 BCC 凭据关联的实例 ID。
     */
    @JsonProperty("BccInstanceId")
    private String bccInstanceId;

    /**
     * 凭据描述。
     */
    @JsonProperty("Description")
    private String description;

    /**
     * 是否开启轮转。
     */
    @JsonProperty("RotateEnable")
    private Boolean rotateEnable;

    /**
     * 轮转周期。
     */
    @JsonProperty("RotateInterval")
    private Integer rotateInterval;

    /**
     * 初始凭据版本。
     */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    public String getSecreteName() {
        return secreteName;
    }

    public CreateSecretRequest setSecreteName(String secreteName) {
        this.secreteName = secreteName;
        return this;
    }

    public String getSecretType() {
        return secretType;
    }

    public CreateSecretRequest setSecretType(String secretType) {
        this.secretType = secretType;
        return this;
    }

    public String getSecretData() {
        return secretData;
    }

    public CreateSecretRequest setSecretData(String secretData) {
        this.secretData = secretData;
        return this;
    }

    public String getKmsKeyId() {
        return kmsKeyId;
    }

    public CreateSecretRequest setKmsKeyId(String kmsKeyId) {
        this.kmsKeyId = kmsKeyId;
        return this;
    }

    public String getRdsInstanceId() {
        return rdsInstanceId;
    }

    public CreateSecretRequest setRdsInstanceId(String rdsInstanceId) {
        this.rdsInstanceId = rdsInstanceId;
        return this;
    }

    public String getBccInstanceId() {
        return bccInstanceId;
    }

    public CreateSecretRequest setBccInstanceId(String bccInstanceId) {
        this.bccInstanceId = bccInstanceId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateSecretRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Boolean getRotateEnable() {
        return rotateEnable;
    }

    public CreateSecretRequest setRotateEnable(Boolean rotateEnable) {
        this.rotateEnable = rotateEnable;
        return this;
    }

    public Integer getRotateInterval() {
        return rotateInterval;
    }

    public CreateSecretRequest setRotateInterval(Integer rotateInterval) {
        this.rotateInterval = rotateInterval;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public CreateSecretRequest setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    /** 将RDS 凭据内容编码为服务要求的 JSON 字符串。 */
    public CreateSecretRequest withRdsSecretData(RdsSecretData data) {
        return setSecretData(data == null ? null : JsonUtils.toJsonString(data));
    }

    /** 将BCC 凭据内容编码为服务要求的 JSON 字符串。 */
    public CreateSecretRequest withBccSecretData(SecretBccModel data) {
        return setSecretData(data == null ? null : JsonUtils.toJsonString(data));
    }
}
