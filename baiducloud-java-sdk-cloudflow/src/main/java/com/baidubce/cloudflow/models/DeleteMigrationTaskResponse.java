package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteMigrationTaskResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    public Boolean getSuccess() {
        return success;
    }

    public DeleteMigrationTaskResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteMigrationTaskResponse{" + "success=" + success + "\n" + "}";
    }

}
