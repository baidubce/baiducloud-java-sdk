package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateClusterDiskEncrypResponse extends BaseBceResponse {

    /**
    * 操作是否成功
    */
    private Boolean success;

    /**
    * 创建的工作流 ID，可用于查询操作进度
    */
    private String workflowID;

    public Boolean getSuccess() {
        return success;
    }

    public UpdateClusterDiskEncrypResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getWorkflowID() {
        return workflowID;
    }

    public UpdateClusterDiskEncrypResponse setWorkflowID(String workflowID) {
        this.workflowID = workflowID;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateClusterDiskEncrypResponse{" + "success=" + success + "\n" + "workflowID=" + workflowID + "\n" + "}";
    }

}
