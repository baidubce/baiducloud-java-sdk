package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListMigrationTasksSimpleResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 任务精简信息列表
    */
    private List<TaskSimpleInfo> result;

    public Boolean getSuccess() {
        return success;
    }

    public ListMigrationTasksSimpleResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public List<TaskSimpleInfo> getResult() {
        return result;
    }

    public ListMigrationTasksSimpleResponse setResult(List<TaskSimpleInfo> result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "ListMigrationTasksSimpleResponse{" + "success=" + success + "\n" + "result=" + result + "\n" + "}";
    }

}
