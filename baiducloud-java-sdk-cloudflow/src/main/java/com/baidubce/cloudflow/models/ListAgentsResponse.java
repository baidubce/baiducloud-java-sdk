package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAgentsResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * Agent 数量
    */
    private Integer totalCount;

    /**
    * Agent 列表
    */
    private List<Object> result;

    /**
    * Agent 名称，同一用户内唯一
    */
    @JsonProperty("result[].name")
    private String resultName;

    /**
    * Agent 最近一次注册时上报的版本号
    */
    @JsonProperty("result[].version")
    private String resultVersion;

    /**
    * 是否在线
    */
    @JsonProperty("result[].online")
    private Boolean resultOnline;

    /**
    * 最后心跳时间（Unix时间戳，秒），说明见下文
    */
    @JsonProperty("result[].lastHeartbeatTime")
    private Integer resultLastHeartbeatTime;

    /**
    * Agent 最近一次注册时的来源地址
    */
    @JsonProperty("result[].remoteAddr")
    private String resultRemoteAddr;

    /**
    * 归该 Agent 执行的未删除任务数
    */
    @JsonProperty("result[].ownedTaskCount")
    private Integer resultOwnedTaskCount;

    public Boolean getSuccess() {
        return success;
    }

    public ListAgentsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public ListAgentsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<Object> getResult() {
        return result;
    }

    public ListAgentsResponse setResult(List<Object> result) {
        this.result = result;
        return this;
    }

    public String getResultName() {
        return resultName;
    }

    public ListAgentsResponse setResultName(String resultName) {
        this.resultName = resultName;
        return this;
    }

    public String getResultVersion() {
        return resultVersion;
    }

    public ListAgentsResponse setResultVersion(String resultVersion) {
        this.resultVersion = resultVersion;
        return this;
    }

    public Boolean getResultOnline() {
        return resultOnline;
    }

    public ListAgentsResponse setResultOnline(Boolean resultOnline) {
        this.resultOnline = resultOnline;
        return this;
    }

    public Integer getResultLastHeartbeatTime() {
        return resultLastHeartbeatTime;
    }

    public ListAgentsResponse setResultLastHeartbeatTime(Integer resultLastHeartbeatTime) {
        this.resultLastHeartbeatTime = resultLastHeartbeatTime;
        return this;
    }

    public String getResultRemoteAddr() {
        return resultRemoteAddr;
    }

    public ListAgentsResponse setResultRemoteAddr(String resultRemoteAddr) {
        this.resultRemoteAddr = resultRemoteAddr;
        return this;
    }

    public Integer getResultOwnedTaskCount() {
        return resultOwnedTaskCount;
    }

    public ListAgentsResponse setResultOwnedTaskCount(Integer resultOwnedTaskCount) {
        this.resultOwnedTaskCount = resultOwnedTaskCount;
        return this;
    }

    @Override
    public String toString() {
        return "ListAgentsResponse{" + "success=" + success + "\n" + "totalCount=" + totalCount + "\n" + "result=" + result + "\n" + "resultName=" + resultName + "\n"
                + "resultVersion=" + resultVersion + "\n" + "resultOnline=" + resultOnline + "\n" + "resultLastHeartbeatTime=" + resultLastHeartbeatTime + "\n"
                + "resultRemoteAddr=" + resultRemoteAddr + "\n" + "resultOwnedTaskCount=" + resultOwnedTaskCount + "\n" + "}";
    }

}
