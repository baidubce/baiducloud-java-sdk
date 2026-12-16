package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheWhitelistGroupingListResponse extends BaseBceResponse {

    /**
    * 白名单分组查询结果。
    */
    private Object result;

    /**
    * 分组列表。
    */
    @JsonProperty("result.groups")
    private List<Object> resultGroups;

    /**
    * 分组唯一标识。
    */
    @JsonProperty("result.groups[].uuid")
    private String resultGroupsUuid;

    /**
    * 分组名称。
    */
    @JsonProperty("result.groups[].name")
    private String resultGroupsName;

    /**
    * 分组状态。
    */
    @JsonProperty("result.groups[].status")
    private String resultGroupsStatus;

    /**
    * 分组 IP 列表。
    */
    @JsonProperty("result.groups[].ips")
    private List<String> resultGroupsIps;

    public Object getResult() {
        return result;
    }

    public QueryTheWhitelistGroupingListResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    public List<Object> getResultGroups() {
        return resultGroups;
    }

    public QueryTheWhitelistGroupingListResponse setResultGroups(List<Object> resultGroups) {
        this.resultGroups = resultGroups;
        return this;
    }

    public String getResultGroupsUuid() {
        return resultGroupsUuid;
    }

    public QueryTheWhitelistGroupingListResponse setResultGroupsUuid(String resultGroupsUuid) {
        this.resultGroupsUuid = resultGroupsUuid;
        return this;
    }

    public String getResultGroupsName() {
        return resultGroupsName;
    }

    public QueryTheWhitelistGroupingListResponse setResultGroupsName(String resultGroupsName) {
        this.resultGroupsName = resultGroupsName;
        return this;
    }

    public String getResultGroupsStatus() {
        return resultGroupsStatus;
    }

    public QueryTheWhitelistGroupingListResponse setResultGroupsStatus(String resultGroupsStatus) {
        this.resultGroupsStatus = resultGroupsStatus;
        return this;
    }

    public List<String> getResultGroupsIps() {
        return resultGroupsIps;
    }

    public QueryTheWhitelistGroupingListResponse setResultGroupsIps(List<String> resultGroupsIps) {
        this.resultGroupsIps = resultGroupsIps;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTheWhitelistGroupingListResponse{" + "result=" + result + "\n" + "resultGroups=" + resultGroups + "\n" + "resultGroupsUuid=" + resultGroupsUuid + "\n"
                + "resultGroupsName=" + resultGroupsName + "\n" + "resultGroupsStatus=" + resultGroupsStatus + "\n" + "resultGroupsIps=" + resultGroupsIps + "\n" + "}";
    }

}
