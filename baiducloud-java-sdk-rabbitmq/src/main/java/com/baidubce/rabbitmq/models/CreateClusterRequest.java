package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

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
    * 集群类型。当前仅支持 `PROVISIONED`，默认值为 `PROVISIONED`。
    */
    private String type;

    /**
    * 集群配置，详见下表。
    */
    private Object provisioned;

    /**
    * 绑定到集群的标签列表。每个标签必须同时包含 `tagKey` 和 `tagValue`。
    */
    private List<Object> tags;

    /**
    * 标签键。传入标签时必填，不能为空字符串或仅包含空白字符。
    */
    @JsonProperty("tags[].tagKey")
    private String tagsTagKey;

    /**
    * 标签值。传入标签时必填，允许空字符串，不能为 `null`。
    */
    @JsonProperty("tags[].tagValue")
    private String tagsTagValue;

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

    public Object getProvisioned() {
        return provisioned;
    }

    public CreateClusterRequest setProvisioned(Object provisioned) {
        this.provisioned = provisioned;
        return this;
    }

    public List<Object> getTags() {
        return tags;
    }

    public CreateClusterRequest setTags(List<Object> tags) {
        this.tags = tags;
        return this;
    }

    public String getTagsTagKey() {
        return tagsTagKey;
    }

    public CreateClusterRequest setTagsTagKey(String tagsTagKey) {
        this.tagsTagKey = tagsTagKey;
        return this;
    }

    public String getTagsTagValue() {
        return tagsTagValue;
    }

    public CreateClusterRequest setTagsTagValue(String tagsTagValue) {
        this.tagsTagValue = tagsTagValue;
        return this;
    }

}
