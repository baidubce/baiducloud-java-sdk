package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdatePipelineTaskRequest extends BaseBceRequest {

    /**
    * pipelineId
    */
    @JsonIgnore
    private String pipelineId;

    /**
    * 加工任务名称。必须以中文或英文字母开头，其余字符只能是中文、英文字母、数字、`-` 或 `_`，总长度 2 到 128 个字符
    */
    private String name;

    /**
    * 源端日志集，至少 1 个，按请求体整体替换
    */
    private List<PipelineSrc> src;

    /**
    * 加工语句，按请求体整体替换。传入后由服务端做语法校验，不合法时更新失败；不传会清空已有加工语句
    */
    private String dsl;

    /**
    * 目的端日志集，按请求体整体替换。后置加工（`isPreprocessor` 为 false）至少 1 个；前置加工可以不传
    */
    private List<PipelineDest> dest;

    /**
    * 后置加工模式，`0` 持续加工，`1` 历史加工。`MergeUpdate` 会按请求体写入，不传按 `0` 处理，存量是历史加工的任务会被改成持续加工。改为 `1` 时每个源端都必须带 `startTime` 和 `endTime`
    */
    private Integer postMode;

    /**
    * 是否保留加工失败的日志，按请求体整体替换，不传按 false 处理
    */
    private Boolean keepFailureLog;

    /**
    * 失败日志写入的字段名，按请求体整体替换。不传会清空已有值
    */
    private String failureLogKey;

    public String getPipelineId() {
        return pipelineId;
    }

    public UpdatePipelineTaskRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdatePipelineTaskRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<PipelineSrc> getSrc() {
        return src;
    }

    public UpdatePipelineTaskRequest setSrc(List<PipelineSrc> src) {
        this.src = src;
        return this;
    }

    public String getDsl() {
        return dsl;
    }

    public UpdatePipelineTaskRequest setDsl(String dsl) {
        this.dsl = dsl;
        return this;
    }

    public List<PipelineDest> getDest() {
        return dest;
    }

    public UpdatePipelineTaskRequest setDest(List<PipelineDest> dest) {
        this.dest = dest;
        return this;
    }

    public Integer getPostMode() {
        return postMode;
    }

    public UpdatePipelineTaskRequest setPostMode(Integer postMode) {
        this.postMode = postMode;
        return this;
    }

    public Boolean getKeepFailureLog() {
        return keepFailureLog;
    }

    public UpdatePipelineTaskRequest setKeepFailureLog(Boolean keepFailureLog) {
        this.keepFailureLog = keepFailureLog;
        return this;
    }

    public String getFailureLogKey() {
        return failureLogKey;
    }

    public UpdatePipelineTaskRequest setFailureLogKey(String failureLogKey) {
        this.failureLogKey = failureLogKey;
        return this;
    }

}
