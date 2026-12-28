package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLLMUsersResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 失败时返回的错误说明。
    */
    private String message;

    /**
    * 失败时返回的请求 ID，可用于排查问题。
    */
    private String requestId;

    /**
    * 符合条件的用户总数，不受分页影响。
    */
    private Integer total;

    /**
    * 当前页用户列表。
    */
    private List<LLMUser> users;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeLLMUsersResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeLLMUsersResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeLLMUsersResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeLLMUsersResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Integer getTotal() {
        return total;
    }

    public DescribeLLMUsersResponse setTotal(Integer total) {
        this.total = total;
        return this;
    }

    public List<LLMUser> getUsers() {
        return users;
    }

    public DescribeLLMUsersResponse setUsers(List<LLMUser> users) {
        this.users = users;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeLLMUsersResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "total=" + total
                + "\n" + "users=" + users + "\n" + "}";
    }

}
