package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DomainInfoList {
    /**
     * 该端口路由绑定的自定义域名
     */
    private List<DomainInfo> domains;

    /**
     * webDomains
     */
    private WebDomainConf webDomains;

    public DomainInfoList setDomains(List<DomainInfo> domains) {
        this.domains = domains;
        return this;
    }

    public List<DomainInfo> getDomains() {
        return this.domains;
    }

    public DomainInfoList setWebDomains(WebDomainConf webDomains) {
        this.webDomains = webDomains;
        return this;
    }

    public WebDomainConf getWebDomains() {
        return this.webDomains;
    }

    @Override
    public String toString() {
        return "DomainInfoList{" + "domains=" + domains + "\n" + "webDomains=" + webDomains + "\n" + "}";
    }

}