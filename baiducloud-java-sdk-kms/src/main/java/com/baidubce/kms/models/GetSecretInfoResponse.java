package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetSecretInfoResponse extends BaseBceResponse {

    /**
    * 凭据 ID。
    */
    @JsonProperty("SecretId")
    private String secretId;

    /**
    * 凭据名称。
    */
    @JsonProperty("SecretName")
    private String secretName;

    /**
    * `Generic`、`RDS` 或 `BCC`。
    */
    @JsonProperty("SecretType")
    private String secretType;

    /**
    * `Enabled`、`Disabled` 或 `PendingDeletion`。
    */
    @JsonProperty("SecretStatus")
    private String secretStatus;

    /**
    * 密钥 ID；空字符串表示系统托管密钥。
    */
    @JsonProperty("KmsKeyId")
    private String kmsKeyId;

    /**
    * 凭据描述。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 创建时间。
    */
    @JsonProperty("CreateTime")
    private String createTime;

    /**
    * 最近更新时间。
    */
    @JsonProperty("UpdateTime")
    private String updateTime;

    /**
    * 最近一次轮转时间；官网示例未轮转时为 `-`。
    */
    @JsonProperty("PrevRotateTime")
    private String prevRotateTime;

    /**
    * 关联的 BCC 实例 ID，BCC 类型时返回。
    */
    @JsonProperty("BccInstanceId")
    private String bccInstanceId;

    /**
    * 关联的 RDS 实例 ID，RDS 类型时返回。
    */
    @JsonProperty("RdsInstanceId")
    private String rdsInstanceId;

    /**
    * 账号模式：`0` 不区分、`1` 单账号、`2` 双账号。
    */
    @JsonProperty("AccountMode")
    private Integer accountMode;

    /**
    * 通用凭据版本列表。
    */
    @JsonProperty("GenericSecretList")
    private List<Object> genericSecretList;

    /**
    * 通用凭据版本。
    */
    @JsonProperty("GenericSecretList[].version")
    private String genericSecretListVersion;

    /**
    * `Current`（当前）、`Previous`（上一版本）或 `-`（其他）。
    */
    @JsonProperty("GenericSecretList[].status")
    private String genericSecretListStatus;

    /**
    * 该版本的创建时间。
    */
    @JsonProperty("GenericSecretList[].createTime")
    private String genericSecretListCreateTime;

    /**
    * BCC 凭据列表。
    */
    @JsonProperty("BccSecretList")
    private List<String> bccSecretList;

    /**
    * RDS 凭据列表。
    */
    @JsonProperty("RdsSecretList")
    private List<String> rdsSecretList;

    /**
    * 轮转开关；此字段见官网响应示例，未列入官网参数表。
    */
    @JsonProperty("RotateEnabled")
    private Boolean rotateEnabled;

    /**
    * 轮转周期；此字段见官网响应示例，未列入官网参数表。
    */
    @JsonProperty("RotateInterval")
    private Integer rotateInterval;

    public String getSecretId() {
        return secretId;
    }

    public GetSecretInfoResponse setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretName() {
        return secretName;
    }

    public GetSecretInfoResponse setSecretName(String secretName) {
        this.secretName = secretName;
        return this;
    }

    public String getSecretType() {
        return secretType;
    }

    public GetSecretInfoResponse setSecretType(String secretType) {
        this.secretType = secretType;
        return this;
    }

    public String getSecretStatus() {
        return secretStatus;
    }

    public GetSecretInfoResponse setSecretStatus(String secretStatus) {
        this.secretStatus = secretStatus;
        return this;
    }

    public String getKmsKeyId() {
        return kmsKeyId;
    }

    public GetSecretInfoResponse setKmsKeyId(String kmsKeyId) {
        this.kmsKeyId = kmsKeyId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public GetSecretInfoResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public GetSecretInfoResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public GetSecretInfoResponse setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getPrevRotateTime() {
        return prevRotateTime;
    }

    public GetSecretInfoResponse setPrevRotateTime(String prevRotateTime) {
        this.prevRotateTime = prevRotateTime;
        return this;
    }

    public String getBccInstanceId() {
        return bccInstanceId;
    }

    public GetSecretInfoResponse setBccInstanceId(String bccInstanceId) {
        this.bccInstanceId = bccInstanceId;
        return this;
    }

    public String getRdsInstanceId() {
        return rdsInstanceId;
    }

    public GetSecretInfoResponse setRdsInstanceId(String rdsInstanceId) {
        this.rdsInstanceId = rdsInstanceId;
        return this;
    }

    public Integer getAccountMode() {
        return accountMode;
    }

    public GetSecretInfoResponse setAccountMode(Integer accountMode) {
        this.accountMode = accountMode;
        return this;
    }

    public List<Object> getGenericSecretList() {
        return genericSecretList;
    }

    public GetSecretInfoResponse setGenericSecretList(List<Object> genericSecretList) {
        this.genericSecretList = genericSecretList;
        return this;
    }

    public String getGenericSecretListVersion() {
        return genericSecretListVersion;
    }

    public GetSecretInfoResponse setGenericSecretListVersion(String genericSecretListVersion) {
        this.genericSecretListVersion = genericSecretListVersion;
        return this;
    }

    public String getGenericSecretListStatus() {
        return genericSecretListStatus;
    }

    public GetSecretInfoResponse setGenericSecretListStatus(String genericSecretListStatus) {
        this.genericSecretListStatus = genericSecretListStatus;
        return this;
    }

    public String getGenericSecretListCreateTime() {
        return genericSecretListCreateTime;
    }

    public GetSecretInfoResponse setGenericSecretListCreateTime(String genericSecretListCreateTime) {
        this.genericSecretListCreateTime = genericSecretListCreateTime;
        return this;
    }

    public List<String> getBccSecretList() {
        return bccSecretList;
    }

    public GetSecretInfoResponse setBccSecretList(List<String> bccSecretList) {
        this.bccSecretList = bccSecretList;
        return this;
    }

    public List<String> getRdsSecretList() {
        return rdsSecretList;
    }

    public GetSecretInfoResponse setRdsSecretList(List<String> rdsSecretList) {
        this.rdsSecretList = rdsSecretList;
        return this;
    }

    public Boolean getRotateEnabled() {
        return rotateEnabled;
    }

    public GetSecretInfoResponse setRotateEnabled(Boolean rotateEnabled) {
        this.rotateEnabled = rotateEnabled;
        return this;
    }

    public Integer getRotateInterval() {
        return rotateInterval;
    }

    public GetSecretInfoResponse setRotateInterval(Integer rotateInterval) {
        this.rotateInterval = rotateInterval;
        return this;
    }

    @Override
    public String toString() {
        return "GetSecretInfoResponse{" + "secretId=" + secretId + "\n" + "secretName=" + secretName + "\n" + "secretType=" + secretType + "\n" + "secretStatus=" + secretStatus
                + "\n" + "kmsKeyId=" + kmsKeyId + "\n" + "description=" + description + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime + "\n"
                + "prevRotateTime=" + prevRotateTime + "\n" + "bccInstanceId=" + bccInstanceId + "\n" + "rdsInstanceId=" + rdsInstanceId + "\n" + "accountMode=" + accountMode
                + "\n" + "genericSecretList=" + genericSecretList + "\n" + "genericSecretListVersion=" + genericSecretListVersion + "\n" + "genericSecretListStatus="
                + genericSecretListStatus + "\n" + "genericSecretListCreateTime=" + genericSecretListCreateTime + "\n" + "bccSecretList=" + bccSecretList + "\n" + "rdsSecretList="
                + rdsSecretList + "\n" + "rotateEnabled=" + rotateEnabled + "\n" + "rotateInterval=" + rotateInterval + "\n" + "}";
    }

}
