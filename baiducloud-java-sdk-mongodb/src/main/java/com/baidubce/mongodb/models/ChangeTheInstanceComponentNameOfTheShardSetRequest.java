package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeTheInstanceComponentNameOfTheShardSetRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * nodeId
    */
    @JsonIgnore
    private String nodeId;

    /**
    * 实例名，要求： 1）支持大小写字母、数字、汉字以及-\_ /.等特殊字符，必须以字母开头； 2）长度限制为1~65。
    */
    private String nodeName;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeTheInstanceComponentNameOfTheShardSetRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getNodeId() {
        return nodeId;
    }

    public ChangeTheInstanceComponentNameOfTheShardSetRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public String getNodeName() {
        return nodeName;
    }

    public ChangeTheInstanceComponentNameOfTheShardSetRequest setNodeName(String nodeName) {
        this.nodeName = nodeName;
        return this;
    }

}
