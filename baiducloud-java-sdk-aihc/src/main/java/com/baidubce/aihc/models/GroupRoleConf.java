package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupRoleConf {
    /**
     * 必填。角色名，PD分离场景使用prefill或decode；后端基础校验要求非空且组内唯一，未固定为这两个名称。角色对应的服务名由后端生成为「groupName-roleName」，长度不超过64
     */
    private String roleName;

    /**
     * 条件必填。加速芯片类型，容器申请了加速卡时必填
     */
    private String acceleratorType;

    /**
     * 选填。取值 ""（默认）、fed、deployment
     */
    private String workloadType;

    /**
     * 必填。部署实例数，取值>=0
     */
    private Integer instanceCount;

    /**
     * resourcePool
     */
    private RoleResourcePoolConf resourcePool;

    /**
     * storage
     */
    private StorageConf storage;

    /**
     * 必填。容器信息，至少1个。开启调度器时每个角色只能有1个容器，且该容器只能暴露1个端口，两个角色的端口必须相同
     */
    private List<ContainerConf> containers;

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
     * llmScheduler
     */
    private LlmSchedulerConf llmScheduler;

    /**
     * alertConf
     */
    private AlertConf alertConf;

    public GroupRoleConf setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public GroupRoleConf setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }

    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    public GroupRoleConf setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public String getWorkloadType() {
        return this.workloadType;
    }

    public GroupRoleConf setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
        return this;
    }

    public Integer getInstanceCount() {
        return this.instanceCount;
    }

    public GroupRoleConf setResourcePool(RoleResourcePoolConf resourcePool) {
        this.resourcePool = resourcePool;
        return this;
    }

    public RoleResourcePoolConf getResourcePool() {
        return this.resourcePool;
    }

    public GroupRoleConf setStorage(StorageConf storage) {
        this.storage = storage;
        return this;
    }

    public StorageConf getStorage() {
        return this.storage;
    }

    public GroupRoleConf setContainers(List<ContainerConf> containers) {
        this.containers = containers;
        return this;
    }

    public List<ContainerConf> getContainers() {
        return this.containers;
    }

    public GroupRoleConf setLog(LogConf log) {
        this.log = log;
        return this;
    }

    public LogConf getLog() {
        return this.log;
    }

    public GroupRoleConf setDeploy(DeployConf deploy) {
        this.deploy = deploy;
        return this;
    }

    public DeployConf getDeploy() {
        return this.deploy;
    }

    public GroupRoleConf setMisc(Misc misc) {
        this.misc = misc;
        return this;
    }

    public Misc getMisc() {
        return this.misc;
    }

    public GroupRoleConf setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return this.llmScheduler;
    }

    public GroupRoleConf setAlertConf(AlertConf alertConf) {
        this.alertConf = alertConf;
        return this;
    }

    public AlertConf getAlertConf() {
        return this.alertConf;
    }

    @Override
    public String toString() {
        return "GroupRoleConf{" + "roleName=" + roleName + "\n" + "acceleratorType=" + acceleratorType + "\n" + "workloadType=" + workloadType + "\n" + "instanceCount="
                + instanceCount + "\n" + "resourcePool=" + resourcePool + "\n" + "storage=" + storage + "\n" + "containers=" + containers + "\n" + "log=" + log + "\n" + "deploy="
                + deploy + "\n" + "misc=" + misc + "\n" + "llmScheduler=" + llmScheduler + "\n" + "alertConf=" + alertConf + "\n" + "}";
    }

}