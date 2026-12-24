package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DomainInfo {
    /**
     * 域名
     */
    private String address;

    /**
     * 域名支持的协议，HTTP、HTTPS
     */
    private List<String> protocols;

    public DomainInfo setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getAddress() {
        return this.address;
    }

    public DomainInfo setProtocols(List<String> protocols) {
        this.protocols = protocols;
        return this;
    }

    public List<String> getProtocols() {
        return this.protocols;
    }

    @Override
    public String toString() {
        return "DomainInfo{" + "address=" + address + "\n" + "protocols=" + protocols + "\n" + "}";
    }

}