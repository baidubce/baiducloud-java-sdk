package com.baidubce.aihc.models;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccessConf {
    /**
     * 选填。是否开启公网访问，不填默认false
     */
    private Boolean publicAccess;

    /**
     * 选填。开启公网时且networkType为空时必填，选用的EIP IP地址
     */
    private String eip;

    /**
     * aiGateway
     */
    private AiGatewayConf aiGateway;

    /**
     * 选填。网络类型： 空 或者 aiGateway
     */
    private String networkType;

    /**
     * 选填。blb id，networkType设置为""时，blb id须设置
     */
    private String blbId;

    /**
     * 选填。kubernetes service labels
     */
    private Map<String, String> serviceLabels;

    /**
     * 选填。kubernetes service annotations
     */
    private Map<String, String> serviceAnnotations;

    public AccessConf setPublicAccess(Boolean publicAccess) {
        this.publicAccess = publicAccess;
        return this;
    }

    public Boolean getPublicAccess() {
        return this.publicAccess;
    }

    public AccessConf setEip(String eip) {
        this.eip = eip;
        return this;
    }

    public String getEip() {
        return this.eip;
    }

    public AccessConf setAiGateway(AiGatewayConf aiGateway) {
        this.aiGateway = aiGateway;
        return this;
    }

    public AiGatewayConf getAiGateway() {
        return this.aiGateway;
    }

    public AccessConf setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public AccessConf setBlbId(String blbId) {
        this.blbId = blbId;
        return this;
    }

    public String getBlbId() {
        return this.blbId;
    }

    public AccessConf setServiceLabels(Map<String, String> serviceLabels) {
        this.serviceLabels = serviceLabels;
        return this;
    }

    public Map<String, String> getServiceLabels() {
        return this.serviceLabels;
    }

    public AccessConf setServiceAnnotations(Map<String, String> serviceAnnotations) {
        this.serviceAnnotations = serviceAnnotations;
        return this;
    }

    public Map<String, String> getServiceAnnotations() {
        return this.serviceAnnotations;
    }

    @Override
    public String toString() {
        return "AccessConf{" + "publicAccess=" + publicAccess + "\n" + "eip=" + eip + "\n" + "aiGateway=" + aiGateway + "\n" + "networkType=" + networkType + "\n" + "blbId="
                + blbId + "\n" + "serviceLabels=" + serviceLabels + "\n" + "serviceAnnotations=" + serviceAnnotations + "\n" + "}";
    }

}