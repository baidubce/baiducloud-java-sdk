package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ViewInstanceUpgradableMinorVersionsResponse extends BaseBceResponse {

    /**
    * 实例可升级的小版本列表信息
    */
    private List<RdsMinorVersionList> rdsMinorVersionList;

    public List<RdsMinorVersionList> getRdsMinorVersionList() {
        return rdsMinorVersionList;
    }

    public ViewInstanceUpgradableMinorVersionsResponse setRdsMinorVersionList(List<RdsMinorVersionList> rdsMinorVersionList) {
        this.rdsMinorVersionList = rdsMinorVersionList;
        return this;
    }

    @Override
    public String toString() {
        return "ViewInstanceUpgradableMinorVersionsResponse{" + "rdsMinorVersionList=" + rdsMinorVersionList + "\n" + "}";
    }

}
