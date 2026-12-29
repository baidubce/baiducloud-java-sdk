package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigureAPIServerCertSAN {
    /**
     * 集群 ID（需与 URL 参数中的 clusterID 一致）
     */
    private String clusterID;

    /**
     * 新的证书 SAN 列表，支持域名或 IP 地址格式
     */
    private List<String> apiServerCertSAN;

    public ConfigureAPIServerCertSAN setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getClusterID() {
        return this.clusterID;
    }

    public ConfigureAPIServerCertSAN setApiServerCertSAN(List<String> apiServerCertSAN) {
        this.apiServerCertSAN = apiServerCertSAN;
        return this;
    }

    public List<String> getApiServerCertSAN() {
        return this.apiServerCertSAN;
    }

    @Override
    public String toString() {
        return "ConfigureAPIServerCertSAN{" + "clusterID=" + clusterID + "\n" + "apiServerCertSAN=" + apiServerCertSAN + "\n" + "}";
    }

}