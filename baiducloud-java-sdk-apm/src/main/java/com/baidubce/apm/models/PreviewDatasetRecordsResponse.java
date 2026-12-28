package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PreviewDatasetRecordsResponse extends BaseBceResponse {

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
    * 数据集记录列表。
    */
    private List<DatasetRecord> records;

    public Boolean getSuccess() {
        return success;
    }

    public PreviewDatasetRecordsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public PreviewDatasetRecordsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public PreviewDatasetRecordsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public PreviewDatasetRecordsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<DatasetRecord> getRecords() {
        return records;
    }

    public PreviewDatasetRecordsResponse setRecords(List<DatasetRecord> records) {
        this.records = records;
        return this;
    }

    @Override
    public String toString() {
        return "PreviewDatasetRecordsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "records="
                + records + "\n" + "}";
    }

}
