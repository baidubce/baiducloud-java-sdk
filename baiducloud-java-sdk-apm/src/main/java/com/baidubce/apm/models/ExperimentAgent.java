package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentAgent {
    /**
     * Agent 服务 ID，必填。
     */
    private String id;

    /**
     * HTTP Method，必填，可选项为[GET, POST]。
     */
    private String method;

    /**
     * HTTP 请求头，传入键和值均为字符串的 JSON 对象，可省略。
     */
    private Object headers;

    /**
     * HTTP Body, 选填。
     */
    private String body;

    public ExperimentAgent setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentAgent setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public ExperimentAgent setHeaders(Object headers) {
        this.headers = headers;
        return this;
    }

    public Object getHeaders() {
        return this.headers;
    }

    public ExperimentAgent setBody(String body) {
        this.body = body;
        return this;
    }

    public String getBody() {
        return this.body;
    }

    @Override
    public String toString() {
        return "ExperimentAgent{" + "id=" + id + "\n" + "method=" + method + "\n" + "headers=" + headers + "\n" + "body=" + body + "\n" + "}";
    }

}