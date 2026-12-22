package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SwitchClusterPublicAccessResponse extends BaseBceResponse {

    /**
    * 本次变更的集群 ID。
    */
    private String clusterId;

    /**
    * 切换公网任务的 ID。可传给[获取任务详情](../任务管理/获取任务详情.md)查询进度。
    */
    private String actionId;

    public String getClusterId() {
        return clusterId;
    }

    public SwitchClusterPublicAccessResponse setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getActionId() {
        return actionId;
    }

    public SwitchClusterPublicAccessResponse setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    @Override
    public String toString() {
        return "SwitchClusterPublicAccessResponse{" + "clusterId=" + clusterId + "\n" + "actionId=" + actionId + "\n" + "}";
    }

}
