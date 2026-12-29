package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class K8SCustomConfig {
    /**
     * 与 Kubernetes API 服务器通信时的 QPS 限制
     */
    private Integer kubeAPIQPS;

    /**
     * 与 Kubernetes API 服务器通信时突发的流量限制
     */
    private Integer kubeAPIBurst;

    public K8SCustomConfig setKubeAPIQPS(Integer kubeAPIQPS) {
        this.kubeAPIQPS = kubeAPIQPS;
        return this;
    }

    public Integer getKubeAPIQPS() {
        return this.kubeAPIQPS;
    }

    public K8SCustomConfig setKubeAPIBurst(Integer kubeAPIBurst) {
        this.kubeAPIBurst = kubeAPIBurst;
        return this;
    }

    public Integer getKubeAPIBurst() {
        return this.kubeAPIBurst;
    }

    @Override
    public String toString() {
        return "K8SCustomConfig{" + "kubeAPIQPS=" + kubeAPIQPS + "\n" + "kubeAPIBurst=" + kubeAPIBurst + "\n" + "}";
    }

}