package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateClusterDeleteProtecResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 集群删除保护状态，true 为打开，false 为关闭
    */
    private Boolean forbidDelete;

    public Boolean getSuccess() {
        return success;
    }

    public UpdateClusterDeleteProtecResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Boolean getForbidDelete() {
        return forbidDelete;
    }

    public UpdateClusterDeleteProtecResponse setForbidDelete(Boolean forbidDelete) {
        this.forbidDelete = forbidDelete;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateClusterDeleteProtecResponse{" + "success=" + success + "\n" + "forbidDelete=" + forbidDelete + "\n" + "}";
    }

}
