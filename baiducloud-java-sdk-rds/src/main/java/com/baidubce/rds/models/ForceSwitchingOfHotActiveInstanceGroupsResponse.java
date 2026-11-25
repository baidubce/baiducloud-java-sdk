package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ForceSwitchingOfHotActiveInstanceGroupsResponse extends BaseBceResponse {

    /**
    * 切换时备库延迟
    */
    private Integer behindMaster;

    public Integer getBehindMaster() {
        return behindMaster;
    }

    public ForceSwitchingOfHotActiveInstanceGroupsResponse setBehindMaster(Integer behindMaster) {
        this.behindMaster = behindMaster;
        return this;
    }

    @Override
    public String toString() {
        return "ForceSwitchingOfHotActiveInstanceGroupsResponse{" + "behindMaster=" + behindMaster + "\n" + "}";
    }

}
