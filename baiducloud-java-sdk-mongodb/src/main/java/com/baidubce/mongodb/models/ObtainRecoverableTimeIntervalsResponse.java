package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ObtainRecoverableTimeIntervalsResponse extends BaseBceResponse {

    /**
    * 可恢复的时间段列表
    */
    private List<Object> recovableTimeRange;

    public List<Object> getRecovableTimeRange() {
        return recovableTimeRange;
    }

    public ObtainRecoverableTimeIntervalsResponse setRecovableTimeRange(List<Object> recovableTimeRange) {
        this.recovableTimeRange = recovableTimeRange;
        return this;
    }

    @Override
    public String toString() {
        return "ObtainRecoverableTimeIntervalsResponse{" + "recovableTimeRange=" + recovableTimeRange + "\n" + "}";
    }

}
