package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelineResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 数据处理管道 ID。
    */
    private String id;

    /**
    * 名称。
    */
    private String name;

    /**
    * 执行状态为RUNNING / PAUSED / SUCCESS / FAILED / TERMINATED。
    */
    private String state;

    /**
    * 执行模式为CONTINUOUS / BACKFILL。
    */
    private String mode;

    /**
    * mode=BACKFILL 时返回。
    */
    private String beginTimestamp;

    /**
    * 结束时间，使用 UTC 时间。
    */
    private String endTimestamp;

    /**
    * 应用名称列表。
    */
    private List<String> serviceNames;

    /**
    * 数据检索表达式。
    */
    private String query;

    /**
    * sourceLogStore
    */
    private LogStoreView sourceLogStore;

    /**
    * columnMapping
    */
    private Mapping columnMapping;

    /**
    * 数据集 ID。
    */
    private String datasetId;

    /**
    * 数据集名称。
    */
    private String datasetName;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 数据粒度。SPAN 表示按调用，TRACE 表示按链路。
    */
    private String granule;

    public Boolean getSuccess() {
        return success;
    }

    public DescribePipelineResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribePipelineResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribePipelineResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribePipelineResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribePipelineResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribePipelineResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribePipelineResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public DescribePipelineResponse setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribePipelineResponse setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return endTimestamp;
    }

    public DescribePipelineResponse setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public List<String> getServiceNames() {
        return serviceNames;
    }

    public DescribePipelineResponse setServiceNames(List<String> serviceNames) {
        this.serviceNames = serviceNames;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public DescribePipelineResponse setQuery(String query) {
        this.query = query;
        return this;
    }

    public LogStoreView getSourceLogStore() {
        return sourceLogStore;
    }

    public DescribePipelineResponse setSourceLogStore(LogStoreView sourceLogStore) {
        this.sourceLogStore = sourceLogStore;
        return this;
    }

    public Mapping getColumnMapping() {
        return columnMapping;
    }

    public DescribePipelineResponse setColumnMapping(Mapping columnMapping) {
        this.columnMapping = columnMapping;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public DescribePipelineResponse setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public DescribePipelineResponse setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribePipelineResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribePipelineResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getGranule() {
        return granule;
    }

    public DescribePipelineResponse setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    @Override
    public String toString() {
        return "DescribePipelineResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id
                + "\n" + "name=" + name + "\n" + "state=" + state + "\n" + "mode=" + mode + "\n" + "beginTimestamp=" + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp
                + "\n" + "serviceNames=" + serviceNames + "\n" + "query=" + query + "\n" + "sourceLogStore=" + sourceLogStore + "\n" + "columnMapping=" + columnMapping + "\n"
                + "datasetId=" + datasetId + "\n" + "datasetName=" + datasetName + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "granule=" + granule + "\n" + "}";
    }

}
