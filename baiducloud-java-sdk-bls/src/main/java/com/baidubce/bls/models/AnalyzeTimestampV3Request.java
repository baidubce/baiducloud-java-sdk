package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnalyzeTimestampV3Request extends BaseBceRequest {

    /**
    * 样例日志中存放时间的字段名
    */
    private String timestampKey;

    /**
    * 时间格式，必须是服务端支持的格式，否则返回 400
    */
    private String dateFormat;

    /**
    * 样例日志
    */
    private String sampleLog;

    public String getTimestampKey() {
        return timestampKey;
    }

    public AnalyzeTimestampV3Request setTimestampKey(String timestampKey) {
        this.timestampKey = timestampKey;
        return this;
    }

    public String getDateFormat() {
        return dateFormat;
    }

    public AnalyzeTimestampV3Request setDateFormat(String dateFormat) {
        this.dateFormat = dateFormat;
        return this;
    }

    public String getSampleLog() {
        return sampleLog;
    }

    public AnalyzeTimestampV3Request setSampleLog(String sampleLog) {
        this.sampleLog = sampleLog;
        return this;
    }

}
