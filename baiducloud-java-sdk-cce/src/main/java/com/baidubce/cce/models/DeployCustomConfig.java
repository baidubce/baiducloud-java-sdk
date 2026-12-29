package com.baidubce.cce.models;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeployCustomConfig {
    /**
     * dockerConfig
     */
    private DockerConfig dockerConfig;

    /**
     * containerdConfig
     */
    private ContainerdConfig containerdConfig;

    /**
     * kubelet 数据目录
     */
    private String kubeletRootDir;

    /**
     * 每秒钟可以执行的镜像仓库拉取操作限值。 此值必须为非负整数，将其设置为 0 表示没有限值
     */
    private Integer registryPullQPS;

    /**
     * 突发性镜像拉取的上限值，允许镜像拉取临时上升到所指定数量，不能超过 registryPullQPS 所设置的约束。此值必须是非负整数。只有 registryPullQPS 参数值大于 0 时才会使用此设置
     */
    private Integer registryBurst;

    /**
     * 每个 Pod 中可使用的 PID 个数上限
     */
    private Integer podPidsLimit;

    /**
     * 每秒钟可创建的事件个数上限。此值必须为非负整数，将其设置为 0 表示没有限值
     */
    private Integer eventRecordQPS;

    /**
     * 突发性事件创建的上限值，允许事件创建临时上升到所指定数量，不过仍然不超过 eventRecordQPS 所设置的约束。此值必须为非负整数，只有 eventRecordQPS > 0 时才会使用此设置
     */
    private Integer eventBurst;

    /**
     * 与 Kubernetes API 服务器通信时的 QPS 限制（每秒查询数）
     */
    private Integer kubeAPIQPS;

    /**
     * 与 Kubernetes API 服务器通信时突发的流量限制，此值必须为非负整数
     */
    private Integer kubeAPIBurst;

    /**
     * 节点 kubelet 上运行的 Pod 个数上限。此值必须为非负整数
     */
    private Integer maxPods;

    /**
     * 要使用的cpuManagerPolicy策略名称，可选[none，static]，默认值为none
     */
    private String cpuManagerPolicy;

    /**
     * 拓扑管理器作用域，可选[pod，container],默认值为container
     */
    private String topologyManagerScope;

    /**
     * 拓扑管理器策略名称，可选[none，best-effort，restricted，single-numa-node]，默认值为none
     */
    private String topologyManagerPolicy;

    /**
     * 是否为设置了CPU限制的容器实施CPU CFS配额约束
     */
    private Boolean cpuCFSQuota;

    /**
     * 部署时执行脚本失败后是否自动封锁节点
     */
    private Boolean postUserScriptFailedAutoCordon;

    /**
     * kubelet绑定地址类型，可选[all，local，hostip]，默认值为hostip
     */
    private String kubeletBindAddressType;

    /**
     * 是否开启资源预留
     */
    @JsonProperty("EnableResourceReserved")
    private Boolean enableResourceReserved;

    /**
     * 资源预留配额，例如 { cpu: 100m, memory: 1000Mi }
     */
    private Map<String, String> kubeReserved;

    /**
     * 是否封锁节点
     */
    private Boolean enableCordon;

    /**
     * 部署前执行脚本, 前端 base64编码后传参
     */
    private String preUserScript;

    /**
     * 部署后执行脚本, 前端 base64编码后传参
     */
    private String postUserScript;

    /**
     * kataConfig
     */
    private KataConfig kataConfig;

    /**
     * 容器内使用的 DNS 解析配置文件。默认值：/etc/resolv.conf
     */
    private String resolvConf;

    /**
     * 设置允许使用的非安全的 sysctl 或 sysctl 通配符
     */
    private String allowedUnsafeSysctls;

    /**
     * 串行拉取镜像。默认值：true
     */
    private Boolean serializeImagePulls;

    /**
     * 硬性驱逐门限
     */
    private Map<String, String> evictionHard;

    /**
     * 软性驱逐阈值
     */
    private Map<String, String> evictionSoft;

    /**
     * 驱逐宽限期，需已设置 evictionSoft
     */
    private Map<String, String> evictionSoftGracePeriod;

    /**
     * 容器的日志文件个数上限。此值必须大于等于 2，且容器运行时需为 containerd。默认值：5
     */
    private Integer containerLogMaxFiles;

    /**
     * 容器日志文件轮换生成新文件的最大阈值。容器运行时需为 containerd
     */
    private String containerLogMaxSize;

    /**
     * 实验性特性的特性开关组
     */
    private Map<String, Boolean> featureGates;

    /**
     * kubelet 无鉴权只读端口
     */
    private Integer readOnlyPort;

    /**
     * 设置 CPU CFS 配额周期值。默认值：100ms
     */
    private Integer cpuCFSQuotaPeriod;

    public DeployCustomConfig setDockerConfig(DockerConfig dockerConfig) {
        this.dockerConfig = dockerConfig;
        return this;
    }

    public DockerConfig getDockerConfig() {
        return this.dockerConfig;
    }

    public DeployCustomConfig setContainerdConfig(ContainerdConfig containerdConfig) {
        this.containerdConfig = containerdConfig;
        return this;
    }

    public ContainerdConfig getContainerdConfig() {
        return this.containerdConfig;
    }

    public DeployCustomConfig setKubeletRootDir(String kubeletRootDir) {
        this.kubeletRootDir = kubeletRootDir;
        return this;
    }

    public String getKubeletRootDir() {
        return this.kubeletRootDir;
    }

    public DeployCustomConfig setRegistryPullQPS(Integer registryPullQPS) {
        this.registryPullQPS = registryPullQPS;
        return this;
    }

    public Integer getRegistryPullQPS() {
        return this.registryPullQPS;
    }

    public DeployCustomConfig setRegistryBurst(Integer registryBurst) {
        this.registryBurst = registryBurst;
        return this;
    }

    public Integer getRegistryBurst() {
        return this.registryBurst;
    }

    public DeployCustomConfig setPodPidsLimit(Integer podPidsLimit) {
        this.podPidsLimit = podPidsLimit;
        return this;
    }

    public Integer getPodPidsLimit() {
        return this.podPidsLimit;
    }

    public DeployCustomConfig setEventRecordQPS(Integer eventRecordQPS) {
        this.eventRecordQPS = eventRecordQPS;
        return this;
    }

    public Integer getEventRecordQPS() {
        return this.eventRecordQPS;
    }

    public DeployCustomConfig setEventBurst(Integer eventBurst) {
        this.eventBurst = eventBurst;
        return this;
    }

    public Integer getEventBurst() {
        return this.eventBurst;
    }

    public DeployCustomConfig setKubeAPIQPS(Integer kubeAPIQPS) {
        this.kubeAPIQPS = kubeAPIQPS;
        return this;
    }

    public Integer getKubeAPIQPS() {
        return this.kubeAPIQPS;
    }

    public DeployCustomConfig setKubeAPIBurst(Integer kubeAPIBurst) {
        this.kubeAPIBurst = kubeAPIBurst;
        return this;
    }

    public Integer getKubeAPIBurst() {
        return this.kubeAPIBurst;
    }

    public DeployCustomConfig setMaxPods(Integer maxPods) {
        this.maxPods = maxPods;
        return this;
    }

    public Integer getMaxPods() {
        return this.maxPods;
    }

    public DeployCustomConfig setCpuManagerPolicy(String cpuManagerPolicy) {
        this.cpuManagerPolicy = cpuManagerPolicy;
        return this;
    }

    public String getCpuManagerPolicy() {
        return this.cpuManagerPolicy;
    }

    public DeployCustomConfig setTopologyManagerScope(String topologyManagerScope) {
        this.topologyManagerScope = topologyManagerScope;
        return this;
    }

    public String getTopologyManagerScope() {
        return this.topologyManagerScope;
    }

    public DeployCustomConfig setTopologyManagerPolicy(String topologyManagerPolicy) {
        this.topologyManagerPolicy = topologyManagerPolicy;
        return this;
    }

    public String getTopologyManagerPolicy() {
        return this.topologyManagerPolicy;
    }

    public DeployCustomConfig setCpuCFSQuota(Boolean cpuCFSQuota) {
        this.cpuCFSQuota = cpuCFSQuota;
        return this;
    }

    public Boolean getCpuCFSQuota() {
        return this.cpuCFSQuota;
    }

    public DeployCustomConfig setPostUserScriptFailedAutoCordon(Boolean postUserScriptFailedAutoCordon) {
        this.postUserScriptFailedAutoCordon = postUserScriptFailedAutoCordon;
        return this;
    }

    public Boolean getPostUserScriptFailedAutoCordon() {
        return this.postUserScriptFailedAutoCordon;
    }

    public DeployCustomConfig setKubeletBindAddressType(String kubeletBindAddressType) {
        this.kubeletBindAddressType = kubeletBindAddressType;
        return this;
    }

    public String getKubeletBindAddressType() {
        return this.kubeletBindAddressType;
    }

    public DeployCustomConfig setEnableResourceReserved(Boolean enableResourceReserved) {
        this.enableResourceReserved = enableResourceReserved;
        return this;
    }

    public Boolean getEnableResourceReserved() {
        return this.enableResourceReserved;
    }

    public DeployCustomConfig setKubeReserved(Map<String, String> kubeReserved) {
        this.kubeReserved = kubeReserved;
        return this;
    }

    public Map<String, String> getKubeReserved() {
        return this.kubeReserved;
    }

    public DeployCustomConfig setEnableCordon(Boolean enableCordon) {
        this.enableCordon = enableCordon;
        return this;
    }

    public Boolean getEnableCordon() {
        return this.enableCordon;
    }

    public DeployCustomConfig setPreUserScript(String preUserScript) {
        this.preUserScript = preUserScript;
        return this;
    }

    public String getPreUserScript() {
        return this.preUserScript;
    }

    public DeployCustomConfig setPostUserScript(String postUserScript) {
        this.postUserScript = postUserScript;
        return this;
    }

    public String getPostUserScript() {
        return this.postUserScript;
    }

    public DeployCustomConfig setKataConfig(KataConfig kataConfig) {
        this.kataConfig = kataConfig;
        return this;
    }

    public KataConfig getKataConfig() {
        return this.kataConfig;
    }

    public DeployCustomConfig setResolvConf(String resolvConf) {
        this.resolvConf = resolvConf;
        return this;
    }

    public String getResolvConf() {
        return this.resolvConf;
    }

    public DeployCustomConfig setAllowedUnsafeSysctls(String allowedUnsafeSysctls) {
        this.allowedUnsafeSysctls = allowedUnsafeSysctls;
        return this;
    }

    public String getAllowedUnsafeSysctls() {
        return this.allowedUnsafeSysctls;
    }

    public DeployCustomConfig setSerializeImagePulls(Boolean serializeImagePulls) {
        this.serializeImagePulls = serializeImagePulls;
        return this;
    }

    public Boolean getSerializeImagePulls() {
        return this.serializeImagePulls;
    }

    public DeployCustomConfig setEvictionHard(Map<String, String> evictionHard) {
        this.evictionHard = evictionHard;
        return this;
    }

    public Map<String, String> getEvictionHard() {
        return this.evictionHard;
    }

    public DeployCustomConfig setEvictionSoft(Map<String, String> evictionSoft) {
        this.evictionSoft = evictionSoft;
        return this;
    }

    public Map<String, String> getEvictionSoft() {
        return this.evictionSoft;
    }

    public DeployCustomConfig setEvictionSoftGracePeriod(Map<String, String> evictionSoftGracePeriod) {
        this.evictionSoftGracePeriod = evictionSoftGracePeriod;
        return this;
    }

    public Map<String, String> getEvictionSoftGracePeriod() {
        return this.evictionSoftGracePeriod;
    }

    public DeployCustomConfig setContainerLogMaxFiles(Integer containerLogMaxFiles) {
        this.containerLogMaxFiles = containerLogMaxFiles;
        return this;
    }

    public Integer getContainerLogMaxFiles() {
        return this.containerLogMaxFiles;
    }

    public DeployCustomConfig setContainerLogMaxSize(String containerLogMaxSize) {
        this.containerLogMaxSize = containerLogMaxSize;
        return this;
    }

    public String getContainerLogMaxSize() {
        return this.containerLogMaxSize;
    }

    public DeployCustomConfig setFeatureGates(Map<String, Boolean> featureGates) {
        this.featureGates = featureGates;
        return this;
    }

    public Map<String, Boolean> getFeatureGates() {
        return this.featureGates;
    }

    public DeployCustomConfig setReadOnlyPort(Integer readOnlyPort) {
        this.readOnlyPort = readOnlyPort;
        return this;
    }

    public Integer getReadOnlyPort() {
        return this.readOnlyPort;
    }

    public DeployCustomConfig setCpuCFSQuotaPeriod(Integer cpuCFSQuotaPeriod) {
        this.cpuCFSQuotaPeriod = cpuCFSQuotaPeriod;
        return this;
    }

    public Integer getCpuCFSQuotaPeriod() {
        return this.cpuCFSQuotaPeriod;
    }

    @Override
    public String toString() {
        return "DeployCustomConfig{" + "dockerConfig=" + dockerConfig + "\n" + "containerdConfig=" + containerdConfig + "\n" + "kubeletRootDir=" + kubeletRootDir + "\n"
                + "registryPullQPS=" + registryPullQPS + "\n" + "registryBurst=" + registryBurst + "\n" + "podPidsLimit=" + podPidsLimit + "\n" + "eventRecordQPS="
                + eventRecordQPS + "\n" + "eventBurst=" + eventBurst + "\n" + "kubeAPIQPS=" + kubeAPIQPS + "\n" + "kubeAPIBurst=" + kubeAPIBurst + "\n" + "maxPods=" + maxPods
                + "\n" + "cpuManagerPolicy=" + cpuManagerPolicy + "\n" + "topologyManagerScope=" + topologyManagerScope + "\n" + "topologyManagerPolicy=" + topologyManagerPolicy
                + "\n" + "cpuCFSQuota=" + cpuCFSQuota + "\n" + "postUserScriptFailedAutoCordon=" + postUserScriptFailedAutoCordon + "\n" + "kubeletBindAddressType="
                + kubeletBindAddressType + "\n" + "enableResourceReserved=" + enableResourceReserved + "\n" + "kubeReserved=" + kubeReserved + "\n" + "enableCordon="
                + enableCordon + "\n" + "preUserScript=" + preUserScript + "\n" + "postUserScript=" + postUserScript + "\n" + "kataConfig=" + kataConfig + "\n" + "resolvConf="
                + resolvConf + "\n" + "allowedUnsafeSysctls=" + allowedUnsafeSysctls + "\n" + "serializeImagePulls=" + serializeImagePulls + "\n" + "evictionHard=" + evictionHard
                + "\n" + "evictionSoft=" + evictionSoft + "\n" + "evictionSoftGracePeriod=" + evictionSoftGracePeriod + "\n" + "containerLogMaxFiles=" + containerLogMaxFiles
                + "\n" + "containerLogMaxSize=" + containerLogMaxSize + "\n" + "featureGates=" + featureGates + "\n" + "readOnlyPort=" + readOnlyPort + "\n" + "cpuCFSQuotaPeriod="
                + cpuCFSQuotaPeriod + "\n" + "}";
    }

}