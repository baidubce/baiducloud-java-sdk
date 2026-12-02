package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestartPipelineRequest extends BaseBceRequest {

    /**
    * 要启动的加工任务 ID。不传或为空数组时不修改任何任务，仍返回成功
    */
    private List<String> ids;

    public List<String> getIds() {
        return ids;
    }

    public RestartPipelineRequest setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

}
