package com.baidubce.pfs.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AvailableVersion {
    /**
     * 版本号
     */
    private String versionNumber;

    /**
     * 该版本下可用的挂载服务信息列表
     */
    private List<AvailableMountServiceInfo> mountServiceInfos;

    public AvailableVersion setVersionNumber(String versionNumber) {
        this.versionNumber = versionNumber;
        return this;
    }

    public String getVersionNumber() {
        return this.versionNumber;
    }

    public AvailableVersion setMountServiceInfos(List<AvailableMountServiceInfo> mountServiceInfos) {
        this.mountServiceInfos = mountServiceInfos;
        return this;
    }

    public List<AvailableMountServiceInfo> getMountServiceInfos() {
        return this.mountServiceInfos;
    }

    @Override
    public String toString() {
        return "AvailableVersion{" + "versionNumber=" + versionNumber + "\n" + "mountServiceInfos=" + mountServiceInfos + "\n" + "}";
    }

}