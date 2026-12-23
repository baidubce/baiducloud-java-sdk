package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterRequest extends BaseBceRequest {

    /**
    * 集群名称，在当前账号和地域内唯一。长度为 1～65 个字符，以英文字母开头，其余字符可使用英文字母、数字、连字符（`-`）、下划线（`_`）、斜杠（`/`）和英文句点（`.`）。
    */
    private String name;

    /**
    * 集群描述。
    */
    private String description;

    /**
    * 部署模式。默认 `HP`，使用 1 个子网。`HA` 使用 2～3 个不同子网，建议分布在不同可用区。
    */
    private String mode;

    /**
    * 集群类型，当前仅支持 `PROVISIONED`，可省略。
    */
    private String type;

    /**
    * provisioned
    */
    private Provisioned provisioned;

    /**
    * 要绑定的标签列表。每个标签都必须提供 `tagKey` 和 `tagValue`。
    */
    private List<Tag> tags;

    public String getName() {
        return name;
    }

    public CreateClusterRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateClusterRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public CreateClusterRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateClusterRequest setType(String type) {
        this.type = type;
        return this;
    }

    public Provisioned getProvisioned() {
        return provisioned;
    }

    public CreateClusterRequest setProvisioned(Provisioned provisioned) {
        this.provisioned = provisioned;
        return this;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public CreateClusterRequest setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

}
