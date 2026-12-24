package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceConf {
    /**
     * 服务名称，需满足正则表达式^[a-z][a-z0-9-]*[a-z0-9]$，长度不高于50
     */
    private String name;

    /**
     * 加速芯片类型
     */
    private String acceleratorType;

    /**
     * fed 或 ""，单机用""，分布式推理使用fed
     */
    private String workloadType;

    /**
     * 部署实例数，取值>=0
     */
    private Integer instanceCount;

    /**
     * resourcePool
     */
    private ResourcePoolConf resourcePool;

    /**
     * storage
     */
    private StorageConf storage;

    /**
     * 服务容器信息
     */
    private List<ContainerConf> containers;

    /**
     * access
     */
    private AccessConf access;

    /**
     * log
     */
    private LogConf log;

    /**
     * deploy
     */
    private DeployConf deploy;

    /**
     * misc
     */
    private Misc misc;

    /**
     * hpa
     */
    private HPAConf hpa;

    /**
     * llmScheduler
     */
    private LlmSchedulerConf llmScheduler;

    /**
     * alertConf
     */
    private AlertConf alertConf;

    /**
     * 所属服务组名称，普通单服务为空
     */
    private String groupName;

    /**
     * 组内角色名称，普通单服务为空
     */
    private String roleName;

    /**
     * 服务描述，为空时可能不返回
     */
    private String description;

    public ServiceConf setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ServiceConf setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }

    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    public ServiceConf setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public String getWorkloadType() {
        return this.workloadType;
    }

    public ServiceConf setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
        return this;
    }

    public Integer getInstanceCount() {
        return this.instanceCount;
    }

    public ServiceConf setResourcePool(ResourcePoolConf resourcePool) {
        this.resourcePool = resourcePool;
        return this;
    }

    public ResourcePoolConf getResourcePool() {
        return this.resourcePool;
    }

    public ServiceConf setStorage(StorageConf storage) {
        this.storage = storage;
        return this;
    }

    public StorageConf getStorage() {
        return this.storage;
    }

    public ServiceConf setContainers(List<ContainerConf> containers) {
        this.containers = containers;
        return this;
    }

    public List<ContainerConf> getContainers() {
        return this.containers;
    }

    public ServiceConf setAccess(AccessConf access) {
        this.access = access;
        return this;
    }

    public AccessConf getAccess() {
        return this.access;
    }

    public ServiceConf setLog(LogConf log) {
        this.log = log;
        return this;
    }

    public LogConf getLog() {
        return this.log;
    }

    public ServiceConf setDeploy(DeployConf deploy) {
        this.deploy = deploy;
        return this;
    }

    public DeployConf getDeploy() {
        return this.deploy;
    }

    public ServiceConf setMisc(Misc misc) {
        this.misc = misc;
        return this;
    }

    public Misc getMisc() {
        return this.misc;
    }

    public ServiceConf setHpa(HPAConf hpa) {
        this.hpa = hpa;
        return this;
    }

    public HPAConf getHpa() {
        return this.hpa;
    }

    public ServiceConf setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return this.llmScheduler;
    }

    public ServiceConf setAlertConf(AlertConf alertConf) {
        this.alertConf = alertConf;
        return this;
    }

    public AlertConf getAlertConf() {
        return this.alertConf;
    }

    public ServiceConf setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public ServiceConf setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public ServiceConf setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "ServiceConf{" + "name=" + name + "\n" + "acceleratorType=" + acceleratorType + "\n" + "workloadType=" + workloadType + "\n" + "instanceCount=" + instanceCount
                + "\n" + "resourcePool=" + resourcePool + "\n" + "storage=" + storage + "\n" + "containers=" + containers + "\n" + "access=" + access + "\n" + "log=" + log + "\n"
                + "deploy=" + deploy + "\n" + "misc=" + misc + "\n" + "hpa=" + hpa + "\n" + "llmScheduler=" + llmScheduler + "\n" + "alertConf=" + alertConf + "\n" + "groupName="
                + groupName + "\n" + "roleName=" + roleName + "\n" + "description=" + description + "\n" + "}";
    }

}