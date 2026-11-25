package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceGroupPreCheckInstanceConnectivityCheckResponse extends BaseBceResponse {

    /**
    * 成功：true；失败：false
    */
    private Boolean result;

    public Boolean getResult() {
        return result;
    }

    public InstanceGroupPreCheckInstanceConnectivityCheckResponse setResult(Boolean result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "InstanceGroupPreCheckInstanceConnectivityCheckResponse{" + "result=" + result + "\n" + "}";
    }

}
