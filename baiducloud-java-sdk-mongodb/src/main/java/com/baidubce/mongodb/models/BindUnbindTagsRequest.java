package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BindUnbindTagsRequest extends BaseBceRequest {

    /**
    * action
    */
    @JsonIgnore
    private String action;

    /**
    * MongoDB 实例 ID
    */
    private String dbInstanceId;

    /**
    * 要绑定、解绑的标签信息
    */
    private List<Tag> tags;

    public String getAction() {
        return action;
    }

    public BindUnbindTagsRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public BindUnbindTagsRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public BindUnbindTagsRequest setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

}
