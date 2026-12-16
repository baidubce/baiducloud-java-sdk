package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTagBindingRelationshipRequest extends BaseBceRequest {

    /**
    * MongoDB 实例 ID
    */
    private String dbInstanceId;

    /**
    * 要操作的标签信息
    */
    private List<Tag> tags;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public UpdateTagBindingRelationshipRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public UpdateTagBindingRelationshipRequest setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

}
