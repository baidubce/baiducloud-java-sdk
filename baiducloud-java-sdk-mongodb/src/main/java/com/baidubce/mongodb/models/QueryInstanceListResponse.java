package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryInstanceListResponse extends BaseBceResponse {

    /**
    * 批量获取列表的查询的起始位置。
    */
    private String marker;

    /**
    * 每页包含的最大数量。
    */
    private Integer maxKeys;

    /**
    * true表示后面还有数据，false表示已经是最后一页
    */
    private Boolean isTruncated;

    /**
    * 获取下一页所需要传递的marker值。当isTruncated为false时，该域不出现
    */
    private String nextMarker;

    /**
    * dbInstances
    */
    private DBInstanceModel dbInstances;

    public String getMarker() {
        return marker;
    }

    public QueryInstanceListResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryInstanceListResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public QueryInstanceListResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryInstanceListResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public DBInstanceModel getDbInstances() {
        return dbInstances;
    }

    public QueryInstanceListResponse setDbInstances(DBInstanceModel dbInstances) {
        this.dbInstances = dbInstances;
        return this;
    }

    @Override
    public String toString() {
        return "QueryInstanceListResponse{" + "marker=" + marker + "\n" + "maxKeys=" + maxKeys + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n"
                + "dbInstances=" + dbInstances + "\n" + "}";
    }

}
