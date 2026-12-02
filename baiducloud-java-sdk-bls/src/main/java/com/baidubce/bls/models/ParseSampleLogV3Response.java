package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ParseSampleLogV3Response extends BaseBceResponse {

    /**
    * 实际使用的解析类型。`json` 固定回写为 `json`，`kv` 固定回写为 `kv`，`regex` 和 `separator` 回写请求中的类型
    */
    private String processType;

    /**
    * 解析出的字段
    */
    private List<FieldInfo> fieldList;

    public String getProcessType() {
        return processType;
    }

    public ParseSampleLogV3Response setProcessType(String processType) {
        this.processType = processType;
        return this;
    }

    public List<FieldInfo> getFieldList() {
        return fieldList;
    }

    public ParseSampleLogV3Response setFieldList(List<FieldInfo> fieldList) {
        this.fieldList = fieldList;
        return this;
    }

    @Override
    public String toString() {
        return "ParseSampleLogV3Response{" + "processType=" + processType + "\n" + "fieldList=" + fieldList + "\n" + "}";
    }

}
