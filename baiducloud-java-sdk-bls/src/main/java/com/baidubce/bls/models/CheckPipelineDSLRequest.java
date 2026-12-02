package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckPipelineDSLRequest extends BaseBceRequest {

    /**
    * 数据加工语句，不能为空。多条语句用换行分隔
    */
    private String dsl;

    /**
    * 输出目标。服务端按账号校验目标个数，非白名单账号的目标用户与当前用户不同时校验目标日志集权限；不传则跳过这两项校验
    */
    private List<PipelineObject> dest;

    /**
    * 输入源。本接口不读取该字段，可传空数组
    */
    private List<PipelineObject> src;

    public String getDsl() {
        return dsl;
    }

    public CheckPipelineDSLRequest setDsl(String dsl) {
        this.dsl = dsl;
        return this;
    }

    public List<PipelineObject> getDest() {
        return dest;
    }

    public CheckPipelineDSLRequest setDest(List<PipelineObject> dest) {
        this.dest = dest;
        return this;
    }

    public List<PipelineObject> getSrc() {
        return src;
    }

    public CheckPipelineDSLRequest setSrc(List<PipelineObject> src) {
        this.src = src;
        return this;
    }

}
