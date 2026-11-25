package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheListOfRecycleBinInstancesResponse extends BaseBceResponse {

    /**
    * 批量获取列表的查询的起始位置，是一个由系统生成的字符串
    */
    private String marker;

    /**
    * true表示后面还有数据，false表示已经是最后一页
    */
    private Boolean isTruncated;

    /**
    * 获取下一页所需要传递的marker值。当isTruncated为false时，该域不出现。
    */
    private String nextMarker;

    /**
    * 每页包含的最大数量(主实例)，最大数量通常不超过1000，缺省值为1000
    */
    private Integer maxKeys;

    /**
    * 由InstanceAbstract对象组成的数组
    */
    private List<InstanceAbstract> instances;

    public String getMarker() {
        return marker;
    }

    public QueryTheListOfRecycleBinInstancesResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public QueryTheListOfRecycleBinInstancesResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryTheListOfRecycleBinInstancesResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryTheListOfRecycleBinInstancesResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<InstanceAbstract> getInstances() {
        return instances;
    }

    public QueryTheListOfRecycleBinInstancesResponse setInstances(List<InstanceAbstract> instances) {
        this.instances = instances;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTheListOfRecycleBinInstancesResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys="
                + maxKeys + "\n" + "instances=" + instances + "\n" + "}";
    }

}
