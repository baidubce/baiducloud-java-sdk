package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateApplicationRecordsResponse extends BaseBceResponse {

    /**
    * records
    */
    private Array records;

    /**
    * 应用记录 ID。
    */
    @JsonProperty("records[].uuid")
    private String recordsUuid;

    /**
    * 实例名称。
    */
    @JsonProperty("records[].instanceName")
    private String recordsInstanceName;

    /**
    * 实例 ID。
    */
    @JsonProperty("records[].instanceId")
    private String recordsInstanceId;

    /**
    * 实例 UUID。
    */
    @JsonProperty("records[].instanceUuid")
    private String recordsInstanceUuid;

    /**
    * 实例所在地域。
    */
    @JsonProperty("records[].region")
    private String recordsRegion;

    /**
    * 实例所在可用区。
    */
    @JsonProperty("records[].zone")
    private String recordsZone;

    /**
    * 应用状态。取值：`applying`：应用中；`success`：成功；`failed`：失败。
    */
    @JsonProperty("records[].status")
    private String recordsStatus;

    /**
    * 应用记录创建时间。
    */
    @JsonProperty("records[].createTime")
    private String recordsCreateTime;

    /**
    * 参数模板实际生效时间。状态为 `applying` 时为空。
    */
    @JsonProperty("records[].applyTime")
    private String recordsApplyTime;

    /**
    * 实例是否已删除。
    */
    @JsonProperty("records[].deleted")
    private Boolean recordsDeleted;

    /**
    * 应用记录总数。
    */
    private Integer totalCount;

    public Array getRecords() {
        return records;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecords(Array records) {
        this.records = records;
        return this;
    }

    public String getRecordsUuid() {
        return recordsUuid;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsUuid(String recordsUuid) {
        this.recordsUuid = recordsUuid;
        return this;
    }

    public String getRecordsInstanceName() {
        return recordsInstanceName;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsInstanceName(String recordsInstanceName) {
        this.recordsInstanceName = recordsInstanceName;
        return this;
    }

    public String getRecordsInstanceId() {
        return recordsInstanceId;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsInstanceId(String recordsInstanceId) {
        this.recordsInstanceId = recordsInstanceId;
        return this;
    }

    public String getRecordsInstanceUuid() {
        return recordsInstanceUuid;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsInstanceUuid(String recordsInstanceUuid) {
        this.recordsInstanceUuid = recordsInstanceUuid;
        return this;
    }

    public String getRecordsRegion() {
        return recordsRegion;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsRegion(String recordsRegion) {
        this.recordsRegion = recordsRegion;
        return this;
    }

    public String getRecordsZone() {
        return recordsZone;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsZone(String recordsZone) {
        this.recordsZone = recordsZone;
        return this;
    }

    public String getRecordsStatus() {
        return recordsStatus;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsStatus(String recordsStatus) {
        this.recordsStatus = recordsStatus;
        return this;
    }

    public String getRecordsCreateTime() {
        return recordsCreateTime;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsCreateTime(String recordsCreateTime) {
        this.recordsCreateTime = recordsCreateTime;
        return this;
    }

    public String getRecordsApplyTime() {
        return recordsApplyTime;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsApplyTime(String recordsApplyTime) {
        this.recordsApplyTime = recordsApplyTime;
        return this;
    }

    public Boolean getRecordsDeleted() {
        return recordsDeleted;
    }

    public QueryParameterTemplateApplicationRecordsResponse setRecordsDeleted(Boolean recordsDeleted) {
        this.recordsDeleted = recordsDeleted;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public QueryParameterTemplateApplicationRecordsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "QueryParameterTemplateApplicationRecordsResponse{" + "records=" + records + "\n" + "recordsUuid=" + recordsUuid + "\n" + "recordsInstanceName="
                + recordsInstanceName + "\n" + "recordsInstanceId=" + recordsInstanceId + "\n" + "recordsInstanceUuid=" + recordsInstanceUuid + "\n" + "recordsRegion="
                + recordsRegion + "\n" + "recordsZone=" + recordsZone + "\n" + "recordsStatus=" + recordsStatus + "\n" + "recordsCreateTime=" + recordsCreateTime + "\n"
                + "recordsApplyTime=" + recordsApplyTime + "\n" + "recordsDeleted=" + recordsDeleted + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
