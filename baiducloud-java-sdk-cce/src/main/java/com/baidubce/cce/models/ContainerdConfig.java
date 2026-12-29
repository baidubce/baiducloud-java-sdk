package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerdConfig {
    /**
     * 自定义 containerd 数据目录
     */
    private String dataRoot;

    /**
     * 自定义 RegistryMirrors
     */
    private List<String> registryMirrors;

    /**
     * 自定义 InsecureRegistries
     */
    private List<String> insecureRegistries;

    public ContainerdConfig setDataRoot(String dataRoot) {
        this.dataRoot = dataRoot;
        return this;
    }

    public String getDataRoot() {
        return this.dataRoot;
    }

    public ContainerdConfig setRegistryMirrors(List<String> registryMirrors) {
        this.registryMirrors = registryMirrors;
        return this;
    }

    public List<String> getRegistryMirrors() {
        return this.registryMirrors;
    }

    public ContainerdConfig setInsecureRegistries(List<String> insecureRegistries) {
        this.insecureRegistries = insecureRegistries;
        return this;
    }

    public List<String> getInsecureRegistries() {
        return this.insecureRegistries;
    }

    @Override
    public String toString() {
        return "ContainerdConfig{" + "dataRoot=" + dataRoot + "\n" + "registryMirrors=" + registryMirrors + "\n" + "insecureRegistries=" + insecureRegistries + "\n" + "}";
    }

}