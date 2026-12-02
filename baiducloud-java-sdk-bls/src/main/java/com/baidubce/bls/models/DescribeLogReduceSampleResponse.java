package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLogReduceSampleResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 请求码，成功为 OK，错误为具体的错误码
    */
    private String code;

    /**
    * 请求成功为空，失败为具体的错误信息
    */
    private String message;

    /**
    * 是否为短语查询
    */
    private Boolean isPhraseQuery;

    /**
    * resultSet
    */
    private ResultSet resultSet;

    /**
    * datasetScanInfo
    */
    private DatasetScanInfo datasetScanInfo;

    /**
    * 当还有更多样例日志时返回，标记下一页位置
    */
    private String nextMarker;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeLogReduceSampleResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeLogReduceSampleResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeLogReduceSampleResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public Boolean getIsPhraseQuery() {
        return isPhraseQuery;
    }

    public DescribeLogReduceSampleResponse setIsPhraseQuery(Boolean isPhraseQuery) {
        this.isPhraseQuery = isPhraseQuery;
        return this;
    }

    public ResultSet getResultSet() {
        return resultSet;
    }

    public DescribeLogReduceSampleResponse setResultSet(ResultSet resultSet) {
        this.resultSet = resultSet;
        return this;
    }

    public DatasetScanInfo getDatasetScanInfo() {
        return datasetScanInfo;
    }

    public DescribeLogReduceSampleResponse setDatasetScanInfo(DatasetScanInfo datasetScanInfo) {
        this.datasetScanInfo = datasetScanInfo;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public DescribeLogReduceSampleResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeLogReduceSampleResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "isPhraseQuery=" + isPhraseQuery + "\n"
                + "resultSet=" + resultSet + "\n" + "datasetScanInfo=" + datasetScanInfo + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
