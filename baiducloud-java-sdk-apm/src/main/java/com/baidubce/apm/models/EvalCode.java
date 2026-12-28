package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalCode {
    /**
     * 脚本语言。支持 PYTHON 和 JAVASCRIPT。
     */
    private String language;

    /**
     * 代码内容，最多 64 KB。须提供 evaluate(ctx) 入口函数并返回包含 score 的对象。
     */
    private String source;

    /**
     * 代码执行超时时间，单位为秒，取值为 1 到 60，默认 10。
     */
    private Integer timeoutSeconds;

    public EvalCode setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getLanguage() {
        return this.language;
    }

    public EvalCode setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public EvalCode setTimeoutSeconds(Integer timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

    public Integer getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    @Override
    public String toString() {
        return "EvalCode{" + "language=" + language + "\n" + "source=" + source + "\n" + "timeoutSeconds=" + timeoutSeconds + "\n" + "}";
    }

}