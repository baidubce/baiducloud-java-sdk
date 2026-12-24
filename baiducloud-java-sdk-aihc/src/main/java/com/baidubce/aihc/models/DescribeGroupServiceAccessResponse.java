package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeGroupServiceAccessResponse extends BaseBceResponse {

    /**
    * 唯一标识请求，用于日志排查
    */
    private String requestId;

    /**
    * 是否开启鉴权
    */
    private Boolean enableAuth;

    /**
    * accessIPs
    */
    private AccessIPConf accessIPs;

    /**
    * 访问端口
    */
    private List<AccessPortConf> accessPorts;

    /**
    * aiGateway
    */
    private GroupAIGateWay aiGateway;

    /**
    * 自定义域名，key为端口号。网关没有绑定自定义域名时为null
    */
    private Map<String, DomainInfoList> domains;

    public String getRequestId() {
        return requestId;
    }

    public DescribeGroupServiceAccessResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Boolean getEnableAuth() {
        return enableAuth;
    }

    public DescribeGroupServiceAccessResponse setEnableAuth(Boolean enableAuth) {
        this.enableAuth = enableAuth;
        return this;
    }

    public AccessIPConf getAccessIPs() {
        return accessIPs;
    }

    public DescribeGroupServiceAccessResponse setAccessIPs(AccessIPConf accessIPs) {
        this.accessIPs = accessIPs;
        return this;
    }

    public List<AccessPortConf> getAccessPorts() {
        return accessPorts;
    }

    public DescribeGroupServiceAccessResponse setAccessPorts(List<AccessPortConf> accessPorts) {
        this.accessPorts = accessPorts;
        return this;
    }

    public GroupAIGateWay getAiGateway() {
        return aiGateway;
    }

    public DescribeGroupServiceAccessResponse setAiGateway(GroupAIGateWay aiGateway) {
        this.aiGateway = aiGateway;
        return this;
    }

    public Map<String, DomainInfoList> getDomains() {
        return domains;
    }

    public DescribeGroupServiceAccessResponse setDomains(Map<String, DomainInfoList> domains) {
        this.domains = domains;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeGroupServiceAccessResponse{" + "requestId=" + requestId + "\n" + "enableAuth=" + enableAuth + "\n" + "accessIPs=" + accessIPs + "\n" + "accessPorts="
                + accessPorts + "\n" + "aiGateway=" + aiGateway + "\n" + "domains=" + domains + "\n" + "}";
    }

}
