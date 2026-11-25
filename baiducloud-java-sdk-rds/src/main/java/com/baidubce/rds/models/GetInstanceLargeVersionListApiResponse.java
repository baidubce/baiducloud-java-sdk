package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetInstanceLargeVersionListApiResponse extends BaseBceResponse {

    /**
    * 实例可升级的大版本列表信息
    */
    private List<MajorVersion> rdsMajorVersionList;

    public List<MajorVersion> getRdsMajorVersionList() {
        return rdsMajorVersionList;
    }

    public GetInstanceLargeVersionListApiResponse setRdsMajorVersionList(List<MajorVersion> rdsMajorVersionList) {
        this.rdsMajorVersionList = rdsMajorVersionList;
        return this;
    }

    @Override
    public String toString() {
        return "GetInstanceLargeVersionListApiResponse{" + "rdsMajorVersionList=" + rdsMajorVersionList + "\n" + "}";
    }

}
