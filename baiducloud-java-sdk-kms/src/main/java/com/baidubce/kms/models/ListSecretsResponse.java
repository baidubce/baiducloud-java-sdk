package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSecretsResponse extends BaseBceResponse {

    /**
    * 返回页号，对应请求中的 `pageNo`。
    */
    private Integer pageNumber;

    /**
    * 页面大小。
    */
    private Integer pageSize;

    /**
    * 凭据总数。
    */
    private Integer totalCount;

    /**
    * 凭据列表，元素字段如下。
    */
    private List<Object> secretsList;

    /**
    * 凭据 ID。
    */
    @JsonProperty("secretsList[].SecretId")
    private String secretsListSecretId;

    /**
    * 凭据名称。
    */
    @JsonProperty("secretsList[].SecretName")
    private String secretsListSecretName;

    /**
    * 凭据版本。
    */
    @JsonProperty("secretsList[].SecretVersion")
    private String secretsListSecretVersion;

    /**
    * 凭据类型：`Generic`、`BCC`、`RDS`。
    */
    @JsonProperty("secretsList[].SecretType")
    private String secretsListSecretType;

    /**
    * 凭据状态：`Enabled`、`Disabled`、`PendingDeletion`。
    */
    @JsonProperty("secretsList[].SecretStatus")
    private String secretsListSecretStatus;

    /**
    * 计划删除时间。
    */
    @JsonProperty("secretsList[].ScheduleDeleteTime")
    private String secretsListScheduleDeleteTime;

    /**
    * 最近一次轮转时间，未轮转时与创建时间一致。
    */
    @JsonProperty("secretsList[].UpdateTime")
    private String secretsListUpdateTime;

    /**
    * 下次轮转时间；官网说明未轮转时与创建时间一致。
    */
    @JsonProperty("secretsList[].NextRotateTime")
    private String secretsListNextRotateTime;

    /**
    * 是否开启轮转。
    */
    @JsonProperty("secretsList[].RotateEnabled")
    private Boolean secretsListRotateEnabled;

    /**
    * 轮转周期；官网列出 7–365，关闭时的示例值为 `0`。
    */
    @JsonProperty("secretsList[].RotateInterval")
    private Integer secretsListRotateInterval;

    public Integer getPageNumber() {
        return pageNumber;
    }

    public ListSecretsResponse setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ListSecretsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public ListSecretsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<Object> getSecretsList() {
        return secretsList;
    }

    public ListSecretsResponse setSecretsList(List<Object> secretsList) {
        this.secretsList = secretsList;
        return this;
    }

    public String getSecretsListSecretId() {
        return secretsListSecretId;
    }

    public ListSecretsResponse setSecretsListSecretId(String secretsListSecretId) {
        this.secretsListSecretId = secretsListSecretId;
        return this;
    }

    public String getSecretsListSecretName() {
        return secretsListSecretName;
    }

    public ListSecretsResponse setSecretsListSecretName(String secretsListSecretName) {
        this.secretsListSecretName = secretsListSecretName;
        return this;
    }

    public String getSecretsListSecretVersion() {
        return secretsListSecretVersion;
    }

    public ListSecretsResponse setSecretsListSecretVersion(String secretsListSecretVersion) {
        this.secretsListSecretVersion = secretsListSecretVersion;
        return this;
    }

    public String getSecretsListSecretType() {
        return secretsListSecretType;
    }

    public ListSecretsResponse setSecretsListSecretType(String secretsListSecretType) {
        this.secretsListSecretType = secretsListSecretType;
        return this;
    }

    public String getSecretsListSecretStatus() {
        return secretsListSecretStatus;
    }

    public ListSecretsResponse setSecretsListSecretStatus(String secretsListSecretStatus) {
        this.secretsListSecretStatus = secretsListSecretStatus;
        return this;
    }

    public String getSecretsListScheduleDeleteTime() {
        return secretsListScheduleDeleteTime;
    }

    public ListSecretsResponse setSecretsListScheduleDeleteTime(String secretsListScheduleDeleteTime) {
        this.secretsListScheduleDeleteTime = secretsListScheduleDeleteTime;
        return this;
    }

    public String getSecretsListUpdateTime() {
        return secretsListUpdateTime;
    }

    public ListSecretsResponse setSecretsListUpdateTime(String secretsListUpdateTime) {
        this.secretsListUpdateTime = secretsListUpdateTime;
        return this;
    }

    public String getSecretsListNextRotateTime() {
        return secretsListNextRotateTime;
    }

    public ListSecretsResponse setSecretsListNextRotateTime(String secretsListNextRotateTime) {
        this.secretsListNextRotateTime = secretsListNextRotateTime;
        return this;
    }

    public Boolean getSecretsListRotateEnabled() {
        return secretsListRotateEnabled;
    }

    public ListSecretsResponse setSecretsListRotateEnabled(Boolean secretsListRotateEnabled) {
        this.secretsListRotateEnabled = secretsListRotateEnabled;
        return this;
    }

    public Integer getSecretsListRotateInterval() {
        return secretsListRotateInterval;
    }

    public ListSecretsResponse setSecretsListRotateInterval(Integer secretsListRotateInterval) {
        this.secretsListRotateInterval = secretsListRotateInterval;
        return this;
    }

    @Override
    public String toString() {
        return "ListSecretsResponse{" + "pageNumber=" + pageNumber + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "secretsList=" + secretsList + "\n"
                + "secretsListSecretId=" + secretsListSecretId + "\n" + "secretsListSecretName=" + secretsListSecretName + "\n" + "secretsListSecretVersion="
                + secretsListSecretVersion + "\n" + "secretsListSecretType=" + secretsListSecretType + "\n" + "secretsListSecretStatus=" + secretsListSecretStatus + "\n"
                + "secretsListScheduleDeleteTime=" + secretsListScheduleDeleteTime + "\n" + "secretsListUpdateTime=" + secretsListUpdateTime + "\n" + "secretsListNextRotateTime="
                + secretsListNextRotateTime + "\n" + "secretsListRotateEnabled=" + secretsListRotateEnabled + "\n" + "secretsListRotateInterval=" + secretsListRotateInterval
                + "\n" + "}";
    }

}
