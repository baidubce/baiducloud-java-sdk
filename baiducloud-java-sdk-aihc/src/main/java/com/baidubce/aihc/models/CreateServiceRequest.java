package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateServiceRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * log
    */
    private LogConf log;

    /**
    * 实例数量，>=0，省略为0；0表示暂不运行实例
    */
    private Integer instanceCount;

    /**
    * misc
    */
    private Misc misc;

    /**
    * resourcePool
    */
    private ResourcePoolConf resourcePool;

    /**
    * deploy
    */
    private DeployConf deploy;

    /**
    * 服务名称，1～50个字符；小写字母开头，以小写字母或数字结尾，中间允许小写字母、数字和连字符；同账号、同地域的推理服务名称不可重复
    */
    private String name;

    /**
    * 加速卡类型；CPU部署可省略或为空，申请加速卡时必须填写与队列匹配的类型
    */
    private String acceleratorType;

    /**
    * 工作负载类型；空字符串为单机，fed为分布式推理，fed时misc.fedPodsPerIns必须>1
    */
    private String workloadType;

    /**
    * 容器配置列表，至少一个容器；容器名称和容器端口号不能重复
    */
    private List<ContainerConf> containers;

    /**
    * storage
    */
    private StorageConf storage;

    /**
    * access
    */
    private AccessConf access;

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
    * 共享模型中的分组关联字段；独立服务创建请省略，不等同于创建多角色服务
    */
    private String groupName;

    /**
    * 共享模型中的角色关联字段；独立服务创建请省略，不可代替name
    */
    private String roleName;

    /**
    * 服务描述，最多200个Unicode字符；省略为空字符串
    */
    private String description;

    public String getClientToken() {
        return clientToken;
    }

    public CreateServiceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public LogConf getLog() {
        return log;
    }

    public CreateServiceRequest setLog(LogConf log) {
        this.log = log;
        return this;
    }

    public Integer getInstanceCount() {
        return instanceCount;
    }

    public CreateServiceRequest setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
        return this;
    }

    public Misc getMisc() {
        return misc;
    }

    public CreateServiceRequest setMisc(Misc misc) {
        this.misc = misc;
        return this;
    }

    public ResourcePoolConf getResourcePool() {
        return resourcePool;
    }

    public CreateServiceRequest setResourcePool(ResourcePoolConf resourcePool) {
        this.resourcePool = resourcePool;
        return this;
    }

    public DeployConf getDeploy() {
        return deploy;
    }

    public CreateServiceRequest setDeploy(DeployConf deploy) {
        this.deploy = deploy;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateServiceRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getAcceleratorType() {
        return acceleratorType;
    }

    public CreateServiceRequest setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }

    public String getWorkloadType() {
        return workloadType;
    }

    public CreateServiceRequest setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public List<ContainerConf> getContainers() {
        return containers;
    }

    public CreateServiceRequest setContainers(List<ContainerConf> containers) {
        this.containers = containers;
        return this;
    }

    public StorageConf getStorage() {
        return storage;
    }

    public CreateServiceRequest setStorage(StorageConf storage) {
        this.storage = storage;
        return this;
    }

    public AccessConf getAccess() {
        return access;
    }

    public CreateServiceRequest setAccess(AccessConf access) {
        this.access = access;
        return this;
    }

    public HPAConf getHpa() {
        return hpa;
    }

    public CreateServiceRequest setHpa(HPAConf hpa) {
        this.hpa = hpa;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return llmScheduler;
    }

    public CreateServiceRequest setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public AlertConf getAlertConf() {
        return alertConf;
    }

    public CreateServiceRequest setAlertConf(AlertConf alertConf) {
        this.alertConf = alertConf;
        return this;
    }

    public String getGroupName() {
        return groupName;
    }

    public CreateServiceRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getRoleName() {
        return roleName;
    }

    public CreateServiceRequest setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateServiceRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
