package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Network {
    /**
     * 是否放行公网。省略时沿用平台默认；显式 true 且 allowOut 含域名时返回 400。
     */
    private Boolean allowInternetAccess;

    /**
     * 
     */
    private List<String> allowOut;

    /**
     * 出网拒绝名单，最多 100 条。元素只能是 IPv4 或 IPv4 CIDR，不得包含 0.0.0.0/0。与平台默认名单取并集。判定顺序为放行 > 拒绝 > 默认放行，同一目标同时命中两个列表时放行。
     */
    private List<String> denyOut;

    /**
     * crossVpc
     */
    private CrossVPC crossVpc;

    public Network setAllowInternetAccess(Boolean allowInternetAccess) {
        this.allowInternetAccess = allowInternetAccess;
        return this;
    }

    public Boolean getAllowInternetAccess() {
        return this.allowInternetAccess;
    }

    public Network setAllowOut(List<String> allowOut) {
        this.allowOut = allowOut;
        return this;
    }

    public List<String> getAllowOut() {
        return this.allowOut;
    }

    public Network setDenyOut(List<String> denyOut) {
        this.denyOut = denyOut;
        return this;
    }

    public List<String> getDenyOut() {
        return this.denyOut;
    }

    public Network setCrossVpc(CrossVPC crossVpc) {
        this.crossVpc = crossVpc;
        return this;
    }

    public CrossVPC getCrossVpc() {
        return this.crossVpc;
    }

    @Override
    public String toString() {
        return "Network{" + "allowInternetAccess=" + allowInternetAccess + "\n" + "allowOut=" + allowOut + "\n" + "denyOut=" + denyOut + "\n" + "crossVpc=" + crossVpc + "\n"
                + "}";
    }

}