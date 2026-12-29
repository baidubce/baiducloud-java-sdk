package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DockerConfig {
    /**
     * 自定义 docker 数据目录
     */
    private String dockerDataRoot;

    /**
     * 自定义 RegistryMirrors
     */
    private List<String> registryMirrors;

    /**
     * 自定义 InsecureRegistries
     */
    private List<String> insecureRegistries;

    /**
     * docker日志大小，默认值为 20m
     */
    private String dockerLogMaxSize;

    /**
     * docker日志保留数，默认值为 10
     */
    private String dockerLogMaxFile;

    /**
     * docker0网桥网段，默认值为 169.254.30.1/28
     */
    private String dockerBIP;

    public DockerConfig setDockerDataRoot(String dockerDataRoot) {
        this.dockerDataRoot = dockerDataRoot;
        return this;
    }

    public String getDockerDataRoot() {
        return this.dockerDataRoot;
    }

    public DockerConfig setRegistryMirrors(List<String> registryMirrors) {
        this.registryMirrors = registryMirrors;
        return this;
    }

    public List<String> getRegistryMirrors() {
        return this.registryMirrors;
    }

    public DockerConfig setInsecureRegistries(List<String> insecureRegistries) {
        this.insecureRegistries = insecureRegistries;
        return this;
    }

    public List<String> getInsecureRegistries() {
        return this.insecureRegistries;
    }

    public DockerConfig setDockerLogMaxSize(String dockerLogMaxSize) {
        this.dockerLogMaxSize = dockerLogMaxSize;
        return this;
    }

    public String getDockerLogMaxSize() {
        return this.dockerLogMaxSize;
    }

    public DockerConfig setDockerLogMaxFile(String dockerLogMaxFile) {
        this.dockerLogMaxFile = dockerLogMaxFile;
        return this;
    }

    public String getDockerLogMaxFile() {
        return this.dockerLogMaxFile;
    }

    public DockerConfig setDockerBIP(String dockerBIP) {
        this.dockerBIP = dockerBIP;
        return this;
    }

    public String getDockerBIP() {
        return this.dockerBIP;
    }

    @Override
    public String toString() {
        return "DockerConfig{" + "dockerDataRoot=" + dockerDataRoot + "\n" + "registryMirrors=" + registryMirrors + "\n" + "insecureRegistries=" + insecureRegistries + "\n"
                + "dockerLogMaxSize=" + dockerLogMaxSize + "\n" + "dockerLogMaxFile=" + dockerLogMaxFile + "\n" + "dockerBIP=" + dockerBIP + "\n" + "}";
    }

}