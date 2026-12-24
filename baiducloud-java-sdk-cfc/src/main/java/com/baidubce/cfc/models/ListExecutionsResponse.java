package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListExecutionsResponse extends BaseBceResponse {

    /**
    * 执行记录对象数组。每项包括字符串字段和毫秒时间戳，字段定义见接口描述。
    */
    private List<Object> executions;

    /**
    * 可选。服务返回此字段时表示执行记录总数。缺省时总数未知，不能按 0 处理。
    */
    private Long total;

    public List<Object> getExecutions() {
        return executions;
    }

    public ListExecutionsResponse setExecutions(List<Object> executions) {
        this.executions = executions;
        return this;
    }

    public Long getTotal() {
        return total;
    }

    public ListExecutionsResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    @Override
    public String toString() {
        return "ListExecutionsResponse{" + "executions=" + executions + "\n" + "total=" + total + "\n" + "}";
    }

}
