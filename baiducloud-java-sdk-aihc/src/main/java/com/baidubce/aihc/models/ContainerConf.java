package com.baidubce.aihc.models;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerConf {
    /**
     * 必填。容器名称，需满足正则表达式`^[a-z0-9]([-a-z0-9]*[a-z0-9])?$`，长度不高于63
     */
    private String name;

    /**
     * 选填。CPU核数；未填写为0，使用显式资源配置时建议填写正整数。多角色服务禁止负数，实际资源需满足队列模板约束
     */
    private Integer cpus;

    /**
     * 选填。内存大小，单位GiB；未填写为0，使用显式资源配置时建议填写正整数。多角色服务禁止负数，实际资源需满足队列模板约束
     */
    private Integer memory;

    /**
     * 选填。加速卡数量（整数）>= 0。与acceleratorCards同时填写时以acceleratorCards为准
     */
    private Integer acceleratorCount;

    /**
     * 选填。真实加速卡数量 >= 0，填写后忽略acceleratorCount。小于1时仅允许一位小数且需队列支持sGPU；大于等于1时必须为整数
     */
    private Float acceleratorCards;

    /**
     * 选填。启动命令
     */
    private List<String> command;

    /**
     * 选填。启动参数
     */
    private List<String> runArgs;

    /**
     * 选填。容器暴露的端口，允许不暴露或暴露多个端口
     */
    private List<PortConf> ports;

    /**
     * 选填。环境变量
     */
    private Map<String, String> envs;

    /**
     * 选填。环境变量可见性配置，key必须已在envs中存在。实例容器信息当前不输出此配置，需通过DescribeService查询服务配置
     */
    private Map<String, EnvConf> envsConf;

    /**
     * image
     */
    private ImageConf image;

    /**
     * 选填。存储挂载，见请求示例
     */
    private List<VolumnMountConf> volumeMounts;

    /**
     * readinessProbe
     */
    private ProbeConf readinessProbe;

    /**
     * startupsProbe
     */
    private ProbeConf startupsProbe;

    /**
     * livenessProbe
     */
    private ProbeConf livenessProbe;

    /**
     * postStart
     */
    private LifecycleHandlerConf postStart;

    /**
     * preStop
     */
    private LifecycleHandlerConf preStop;

    /**
     * 选填。是否为init容器，默认false
     */
    private Boolean isInitContainer;

    public ContainerConf setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ContainerConf setCpus(Integer cpus) {
        this.cpus = cpus;
        return this;
    }

    public Integer getCpus() {
        return this.cpus;
    }

    public ContainerConf setMemory(Integer memory) {
        this.memory = memory;
        return this;
    }

    public Integer getMemory() {
        return this.memory;
    }

    public ContainerConf setAcceleratorCount(Integer acceleratorCount) {
        this.acceleratorCount = acceleratorCount;
        return this;
    }

    public Integer getAcceleratorCount() {
        return this.acceleratorCount;
    }

    public ContainerConf setAcceleratorCards(Float acceleratorCards) {
        this.acceleratorCards = acceleratorCards;
        return this;
    }

    public Float getAcceleratorCards() {
        return this.acceleratorCards;
    }

    public ContainerConf setCommand(List<String> command) {
        this.command = command;
        return this;
    }

    public List<String> getCommand() {
        return this.command;
    }

    public ContainerConf setRunArgs(List<String> runArgs) {
        this.runArgs = runArgs;
        return this;
    }

    public List<String> getRunArgs() {
        return this.runArgs;
    }

    public ContainerConf setPorts(List<PortConf> ports) {
        this.ports = ports;
        return this;
    }

    public List<PortConf> getPorts() {
        return this.ports;
    }

    public ContainerConf setEnvs(Map<String, String> envs) {
        this.envs = envs;
        return this;
    }

    public Map<String, String> getEnvs() {
        return this.envs;
    }

    public ContainerConf setEnvsConf(Map<String, EnvConf> envsConf) {
        this.envsConf = envsConf;
        return this;
    }

    public Map<String, EnvConf> getEnvsConf() {
        return this.envsConf;
    }

    public ContainerConf setImage(ImageConf image) {
        this.image = image;
        return this;
    }

    public ImageConf getImage() {
        return this.image;
    }

    public ContainerConf setVolumeMounts(List<VolumnMountConf> volumeMounts) {
        this.volumeMounts = volumeMounts;
        return this;
    }

    public List<VolumnMountConf> getVolumeMounts() {
        return this.volumeMounts;
    }

    public ContainerConf setReadinessProbe(ProbeConf readinessProbe) {
        this.readinessProbe = readinessProbe;
        return this;
    }

    public ProbeConf getReadinessProbe() {
        return this.readinessProbe;
    }

    public ContainerConf setStartupsProbe(ProbeConf startupsProbe) {
        this.startupsProbe = startupsProbe;
        return this;
    }

    public ProbeConf getStartupsProbe() {
        return this.startupsProbe;
    }

    public ContainerConf setLivenessProbe(ProbeConf livenessProbe) {
        this.livenessProbe = livenessProbe;
        return this;
    }

    public ProbeConf getLivenessProbe() {
        return this.livenessProbe;
    }

    public ContainerConf setPostStart(LifecycleHandlerConf postStart) {
        this.postStart = postStart;
        return this;
    }

    public LifecycleHandlerConf getPostStart() {
        return this.postStart;
    }

    public ContainerConf setPreStop(LifecycleHandlerConf preStop) {
        this.preStop = preStop;
        return this;
    }

    public LifecycleHandlerConf getPreStop() {
        return this.preStop;
    }

    public ContainerConf setIsInitContainer(Boolean isInitContainer) {
        this.isInitContainer = isInitContainer;
        return this;
    }

    public Boolean getIsInitContainer() {
        return this.isInitContainer;
    }

    @Override
    public String toString() {
        return "ContainerConf{" + "name=" + name + "\n" + "cpus=" + cpus + "\n" + "memory=" + memory + "\n" + "acceleratorCount=" + acceleratorCount + "\n" + "acceleratorCards="
                + acceleratorCards + "\n" + "command=" + command + "\n" + "runArgs=" + runArgs + "\n" + "ports=" + ports + "\n" + "envs=" + envs + "\n" + "envsConf=" + envsConf
                + "\n" + "image=" + image + "\n" + "volumeMounts=" + volumeMounts + "\n" + "readinessProbe=" + readinessProbe + "\n" + "startupsProbe=" + startupsProbe + "\n"
                + "livenessProbe=" + livenessProbe + "\n" + "postStart=" + postStart + "\n" + "preStop=" + preStop + "\n" + "isInitContainer=" + isInitContainer + "\n" + "}";
    }

}