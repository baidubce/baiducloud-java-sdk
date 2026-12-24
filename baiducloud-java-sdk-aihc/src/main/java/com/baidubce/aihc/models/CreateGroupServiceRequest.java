package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateGroupServiceRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 服务组名称。只能由小写字母、数字和 `-` 组成，以小写字母开头，以小写字母或数字结尾，长度不超过 32 个字符；同一账号、同一地域下不能重名
    */
    private String groupName;

    /**
    * aiGateway
    */
    private GroupAiGatewayConf aiGateway;

    /**
    * 角色列表，至少1个；启用调度器时必须恰好2个角色、各1个容器和同一个端口。PD分离场景使用prefill和decode
    */
    private List<GroupRoleConf> roles;

    /**
    * llmScheduler
    */
    private LlmSchedulerConf llmScheduler;

    /**
    * 服务组描述，长度不超过 200 个字符
    */
    private String description;

    /**
    * publicModel
    */
    private PublicModelConf publicModel;

    public String getClientToken() {
        return clientToken;
    }

    public CreateGroupServiceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getGroupName() {
        return groupName;
    }

    public CreateGroupServiceRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GroupAiGatewayConf getAiGateway() {
        return aiGateway;
    }

    public CreateGroupServiceRequest setAiGateway(GroupAiGatewayConf aiGateway) {
        this.aiGateway = aiGateway;
        return this;
    }

    public List<GroupRoleConf> getRoles() {
        return roles;
    }

    public CreateGroupServiceRequest setRoles(List<GroupRoleConf> roles) {
        this.roles = roles;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return llmScheduler;
    }

    public CreateGroupServiceRequest setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateGroupServiceRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public PublicModelConf getPublicModel() {
        return publicModel;
    }

    public CreateGroupServiceRequest setPublicModel(PublicModelConf publicModel) {
        this.publicModel = publicModel;
        return this;
    }

}
