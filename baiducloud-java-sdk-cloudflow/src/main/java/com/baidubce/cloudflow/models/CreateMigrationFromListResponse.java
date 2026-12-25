package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMigrationFromListResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 结果对象
    */
    private Object result;

    /**
    * 创建的任务ID列表
    */
    @JsonProperty("result.taskID")
    private List<String> resultTaskID;

    public Boolean getSuccess() {
        return success;
    }

    public CreateMigrationFromListResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public CreateMigrationFromListResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    public List<String> getResultTaskID() {
        return resultTaskID;
    }

    public CreateMigrationFromListResponse setResultTaskID(List<String> resultTaskID) {
        this.resultTaskID = resultTaskID;
        return this;
    }

    @Override
    public String toString() {
        return "CreateMigrationFromListResponse{" + "success=" + success + "\n" + "result=" + result + "\n" + "resultTaskID=" + resultTaskID + "\n" + "}";
    }

}
