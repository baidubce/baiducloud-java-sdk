package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyServiceRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    /**
    * description
    */
    @JsonIgnore
    private String description;

    /**
    * 服务名称，须与原服务一致，不可修改
    */
    private String name;

    /**
    * 容器申请加速卡时必填；CPU服务可为空，建议保留当前配置
    */
    private String acceleratorType;

    /**
    * 须与原服务一致，不可修改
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
    * 服务容器信息，至少1个；需符合队列模板和单容器挂载加速卡等约束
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
    * 服务所属分组；后端保留原值，不支持通过此接口改分组
    */
    private String groupName;

    /**
    * 组内角色名称；建议保留当前值，不能据字段可发送推断角色改名受支持
    */
    private String roleName;

    public String getServiceId() {
        return serviceId;
    }

    public ModifyServiceRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ModifyServiceRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getName() {
        return name;
    }

    public ModifyServiceRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getAcceleratorType() {
        return acceleratorType;
    }

    public ModifyServiceRequest setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }

    public String getWorkloadType() {
        return workloadType;
    }

    public ModifyServiceRequest setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public Integer getInstanceCount() {
        return instanceCount;
    }

    public ModifyServiceRequest setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
        return this;
    }

    public ResourcePoolConf getResourcePool() {
        return resourcePool;
    }

    public ModifyServiceRequest setResourcePool(ResourcePoolConf resourcePool) {
        this.resourcePool = resourcePool;
        return this;
    }

    public StorageConf getStorage() {
        return storage;
    }

    public ModifyServiceRequest setStorage(StorageConf storage) {
        this.storage = storage;
        return this;
    }

    public List<ContainerConf> getContainers() {
        return containers;
    }

    public ModifyServiceRequest setContainers(List<ContainerConf> containers) {
        this.containers = containers;
        return this;
    }

    public AccessConf getAccess() {
        return access;
    }

    public ModifyServiceRequest setAccess(AccessConf access) {
        this.access = access;
        return this;
    }

    public LogConf getLog() {
        return log;
    }

    public ModifyServiceRequest setLog(LogConf log) {
        this.log = log;
        return this;
    }

    public DeployConf getDeploy() {
        return deploy;
    }

    public ModifyServiceRequest setDeploy(DeployConf deploy) {
        this.deploy = deploy;
        return this;
    }

    public Misc getMisc() {
        return misc;
    }

    public ModifyServiceRequest setMisc(Misc misc) {
        this.misc = misc;
        return this;
    }

    public HPAConf getHpa() {
        return hpa;
    }

    public ModifyServiceRequest setHpa(HPAConf hpa) {
        this.hpa = hpa;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return llmScheduler;
    }

    public ModifyServiceRequest setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public AlertConf getAlertConf() {
        return alertConf;
    }

    public ModifyServiceRequest setAlertConf(AlertConf alertConf) {
        this.alertConf = alertConf;
        return this;
    }

    public String getGroupName() {
        return groupName;
    }

    public ModifyServiceRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getRoleName() {
        return roleName;
    }

    public ModifyServiceRequest setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

}
