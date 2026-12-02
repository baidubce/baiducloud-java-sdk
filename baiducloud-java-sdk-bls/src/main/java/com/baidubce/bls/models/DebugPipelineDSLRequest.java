package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DebugPipelineDSLRequest extends BaseBceRequest {

    /**
    * 数据加工语句，不能为空。多条语句用换行分隔
    */
    private String dsl;

    /**
    * 样例日志，1 到 100 条。每条必须是 JSON 对象字符串，否则该条记入 `outputs[].error`，不影响其他日志
    */
    private List<String> sampleLogs;

    public String getDsl() {
        return dsl;
    }

    public DebugPipelineDSLRequest setDsl(String dsl) {
        this.dsl = dsl;
        return this;
    }

    public List<String> getSampleLogs() {
        return sampleLogs;
    }

    public DebugPipelineDSLRequest setSampleLogs(List<String> sampleLogs) {
        this.sampleLogs = sampleLogs;
        return this;
    }

}
