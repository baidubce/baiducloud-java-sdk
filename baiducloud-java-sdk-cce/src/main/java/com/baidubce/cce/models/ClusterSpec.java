package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClusterSpec {
    /**
     * 集群ID. 创建集群时不需要传递此字段
     */
    private String clusterID;

    /**
     * 集群名称. 集群名称只能包含英文大小写字母、数字、-、.、和_ 名称长度不超过65个字符，不可为空
     */
    private String clusterName;

    /**
     * 集群类型，目前仅支持 normal. 默认值 normal
     */
    private String clusterType;

    /**
     * 集群描述
     */
    private String description;

    /**
     * K8S版本号，可选 [ 1.18.9, 1.20.8, 1.21.14, 1.22.5, 1.24.4, 1.26.9  ]
     */
    private String k8sVersion;

    /**
     * 容器运行时类型，可选 [docker, containerd, bci] 一般集群默认值 docker, Serverless集群默认为BCI
     */
    private String runtimeType;

    /**
     * 容器运行时的版本，目前仅支持18.9.2. 默认值18.9.2
     */
    private String runtimeVersion;

    /**
     * VPC ID
     */
    private String vpcID;

    /**
     * VPC 网段 创建集群时无需设置此值
     */
    private String vpcCIDR;

    /**
     * VPC IPv6 网段 创建集群时无需设置此值
     */
    private String vpcCIDRIPv6;

    /**
     * 
     */
    private List<String> plugins;

    /**
     * masterConfig
     */
    private MasterConfig masterConfig;

    /**
     * containerNetworkConfig
     */
    private ContainerNetworkConfig containerNetworkConfig;

    /**
     * k8sCustomConfig
     */
    private K8SCustomConfig k8sCustomConfig;

    /**
     * 插件 Helm 安装配置
     */
    @JsonProperty("PluginsConfig")
    private String pluginsConfig;

    /**
     * 集群删除保护标识，true 表示开启删除保护不允许删除集群；false 表示关闭删除保护允许删除集群
     */
    @JsonProperty("ForbidDelete")
    private Boolean forbidDelete;

    /**
     * resourceChargingOption
     */
    @JsonProperty("ResourceChargingOption")
    private Object resourceChargingOption;

    /**
     * APIServer 认证模式，可选x509、oidc
     */
    @JsonProperty("AuthenticateMode")
    private String authenticateMode;

    /**
     * 标签
     */
    @JsonProperty("Tags")
    private List<Tag> tags;

    public ClusterSpec setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getClusterID() {
        return this.clusterID;
    }

    public ClusterSpec setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public ClusterSpec setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public String getClusterType() {
        return this.clusterType;
    }

    public ClusterSpec setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ClusterSpec setK8sVersion(String k8sVersion) {
        this.k8sVersion = k8sVersion;
        return this;
    }

    public String getK8sVersion() {
        return this.k8sVersion;
    }

    public ClusterSpec setRuntimeType(String runtimeType) {
        this.runtimeType = runtimeType;
        return this;
    }

    public String getRuntimeType() {
        return this.runtimeType;
    }

    public ClusterSpec setRuntimeVersion(String runtimeVersion) {
        this.runtimeVersion = runtimeVersion;
        return this;
    }

    public String getRuntimeVersion() {
        return this.runtimeVersion;
    }

    public ClusterSpec setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcID() {
        return this.vpcID;
    }

    public ClusterSpec setVpcCIDR(String vpcCIDR) {
        this.vpcCIDR = vpcCIDR;
        return this;
    }

    public String getVpcCIDR() {
        return this.vpcCIDR;
    }

    public ClusterSpec setVpcCIDRIPv6(String vpcCIDRIPv6) {
        this.vpcCIDRIPv6 = vpcCIDRIPv6;
        return this;
    }

    public String getVpcCIDRIPv6() {
        return this.vpcCIDRIPv6;
    }

    public ClusterSpec setPlugins(List<String> plugins) {
        this.plugins = plugins;
        return this;
    }

    public List<String> getPlugins() {
        return this.plugins;
    }

    public ClusterSpec setMasterConfig(MasterConfig masterConfig) {
        this.masterConfig = masterConfig;
        return this;
    }

    public MasterConfig getMasterConfig() {
        return this.masterConfig;
    }

    public ClusterSpec setContainerNetworkConfig(ContainerNetworkConfig containerNetworkConfig) {
        this.containerNetworkConfig = containerNetworkConfig;
        return this;
    }

    public ContainerNetworkConfig getContainerNetworkConfig() {
        return this.containerNetworkConfig;
    }

    public ClusterSpec setK8sCustomConfig(K8SCustomConfig k8sCustomConfig) {
        this.k8sCustomConfig = k8sCustomConfig;
        return this;
    }

    public K8SCustomConfig getK8sCustomConfig() {
        return this.k8sCustomConfig;
    }

    public ClusterSpec setPluginsConfig(String pluginsConfig) {
        this.pluginsConfig = pluginsConfig;
        return this;
    }

    public String getPluginsConfig() {
        return this.pluginsConfig;
    }

    public ClusterSpec setForbidDelete(Boolean forbidDelete) {
        this.forbidDelete = forbidDelete;
        return this;
    }

    public Boolean getForbidDelete() {
        return this.forbidDelete;
    }

    public ClusterSpec setResourceChargingOption(Object resourceChargingOption) {
        this.resourceChargingOption = resourceChargingOption;
        return this;
    }

    public Object getResourceChargingOption() {
        return this.resourceChargingOption;
    }

    public ClusterSpec setAuthenticateMode(String authenticateMode) {
        this.authenticateMode = authenticateMode;
        return this;
    }

    public String getAuthenticateMode() {
        return this.authenticateMode;
    }

    public ClusterSpec setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    @Override
    public String toString() {
        return "ClusterSpec{" + "clusterID=" + clusterID + "\n" + "clusterName=" + clusterName + "\n" + "clusterType=" + clusterType + "\n" + "description=" + description + "\n"
                + "k8sVersion=" + k8sVersion + "\n" + "runtimeType=" + runtimeType + "\n" + "runtimeVersion=" + runtimeVersion + "\n" + "vpcID=" + vpcID + "\n" + "vpcCIDR="
                + vpcCIDR + "\n" + "vpcCIDRIPv6=" + vpcCIDRIPv6 + "\n" + "plugins=" + plugins + "\n" + "masterConfig=" + masterConfig + "\n" + "containerNetworkConfig="
                + containerNetworkConfig + "\n" + "k8sCustomConfig=" + k8sCustomConfig + "\n" + "pluginsConfig=" + pluginsConfig + "\n" + "forbidDelete=" + forbidDelete + "\n"
                + "resourceChargingOption=" + resourceChargingOption + "\n" + "authenticateMode=" + authenticateMode + "\n" + "tags=" + tags + "\n" + "}";
    }

}