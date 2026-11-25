package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HotActiveInstanceGroupStrongCuttingResponse extends BaseBceResponse {

    /**
    * 切换时备库延迟
    */
    private Integer behindMaster;

    public Integer getBehindMaster() {
        return behindMaster;
    }

    public HotActiveInstanceGroupStrongCuttingResponse setBehindMaster(Integer behindMaster) {
        this.behindMaster = behindMaster;
        return this;
    }

    @Override
    public String toString() {
        return "HotActiveInstanceGroupStrongCuttingResponse{" + "behindMaster=" + behindMaster + "\n" + "}";
    }

}
