package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePipelineTaskRequest extends BaseBceRequest {

    /**
    * 加工任务名称。必须以中文或英文字母开头，其余字符只能是中文、英文字母、数字、`-` 或 `_`，总长度 2 到 128 个字符
    */
    private String name;

    /**
    * 源端日志集，至少 1 个。前置加工用作默认输入，后置加工从这些日志集消费数据
    */
    private List<PipelineSrc> src;

    /**
    * 加工语句。传入后由服务端做语法校验，不合法时创建失败；不传表示不加工
    */
    private String dsl;

    /**
    * 目的端日志集。后置加工（`isPreprocessor` 为 false）至少 1 个，第一个作为默认输出，其余供 `output` 函数按别名选择；前置加工可以不传
    */
    private List<PipelineDest> dest;

    /**
    * 是否为前置加工。`true` 表示前置加工，作用在写入链路；`false` 或不传表示后置加工，从源日志集消费数据
    */
    private Boolean isPreprocessor;

    /**
    * 后置加工模式，仅后置加工生效。`0` 或不传表示持续加工，`1` 表示历史加工。历史加工时每个源端都必须带 `startTime` 和 `endTime`
    */
    private Integer postMode;

    /**
    * 是否保留加工失败的日志，默认 false
    */
    private Boolean keepFailureLog;

    /**
    * 失败日志写入的字段名。仅 `keepFailureLog` 为 true 时有意义
    */
    private String failureLogKey;

    public String getName() {
        return name;
    }

    public CreatePipelineTaskRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<PipelineSrc> getSrc() {
        return src;
    }

    public CreatePipelineTaskRequest setSrc(List<PipelineSrc> src) {
        this.src = src;
        return this;
    }

    public String getDsl() {
        return dsl;
    }

    public CreatePipelineTaskRequest setDsl(String dsl) {
        this.dsl = dsl;
        return this;
    }

    public List<PipelineDest> getDest() {
        return dest;
    }

    public CreatePipelineTaskRequest setDest(List<PipelineDest> dest) {
        this.dest = dest;
        return this;
    }

    public Boolean getIsPreprocessor() {
        return isPreprocessor;
    }

    public CreatePipelineTaskRequest setIsPreprocessor(Boolean isPreprocessor) {
        this.isPreprocessor = isPreprocessor;
        return this;
    }

    public Integer getPostMode() {
        return postMode;
    }

    public CreatePipelineTaskRequest setPostMode(Integer postMode) {
        this.postMode = postMode;
        return this;
    }

    public Boolean getKeepFailureLog() {
        return keepFailureLog;
    }

    public CreatePipelineTaskRequest setKeepFailureLog(Boolean keepFailureLog) {
        this.keepFailureLog = keepFailureLog;
        return this;
    }

    public String getFailureLogKey() {
        return failureLogKey;
    }

    public CreatePipelineTaskRequest setFailureLogKey(String failureLogKey) {
        this.failureLogKey = failureLogKey;
        return this;
    }

}
