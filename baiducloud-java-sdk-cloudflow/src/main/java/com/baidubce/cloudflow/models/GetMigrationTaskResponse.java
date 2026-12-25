package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetMigrationTaskResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 任务信息列表（通常只有一个元素）
    */
    private List<TaskInfo> result;

    public Boolean getSuccess() {
        return success;
    }

    public GetMigrationTaskResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public List<TaskInfo> getResult() {
        return result;
    }

    public GetMigrationTaskResponse setResult(List<TaskInfo> result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "GetMigrationTaskResponse{" + "success=" + success + "\n" + "result=" + result + "\n" + "}";
    }

}
