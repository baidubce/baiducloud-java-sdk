package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetMigrationResultResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 结果对象
    */
    private Object result;

    /**
    * 失败对象列表文件的预签名下载URL数组
    */
    @JsonProperty("result.failObjectListURLs")
    private List<String> resultFailObjectListURLs;

    public Boolean getSuccess() {
        return success;
    }

    public GetMigrationResultResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public GetMigrationResultResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    public List<String> getResultFailObjectListURLs() {
        return resultFailObjectListURLs;
    }

    public GetMigrationResultResponse setResultFailObjectListURLs(List<String> resultFailObjectListURLs) {
        this.resultFailObjectListURLs = resultFailObjectListURLs;
        return this;
    }

    @Override
    public String toString() {
        return "GetMigrationResultResponse{" + "success=" + success + "\n" + "result=" + result + "\n" + "resultFailObjectListURLs=" + resultFailObjectListURLs + "\n" + "}";
    }

}
