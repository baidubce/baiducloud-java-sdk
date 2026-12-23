package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartClusterResponse extends BaseBceResponse {

    /**
    * 提交启动请求的集群 ID。
    */
    private String clusterId;

    /**
    * 启动任务的 ID。可用此 ID 调用「获取任务详情」查询进度。
    */
    private String actionId;

    public String getClusterId() {
        return clusterId;
    }

    public StartClusterResponse setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getActionId() {
        return actionId;
    }

    public StartClusterResponse setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    @Override
    public String toString() {
        return "StartClusterResponse{" + "clusterId=" + clusterId + "\n" + "actionId=" + actionId + "\n" + "}";
    }

}
