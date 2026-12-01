package com.baidubce.pfs.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MountTargetBindConfig {
    /**
     * 挂载服务 ID
     */
    private String mountTargetId;

    /**
     * 挂载路径
     */
    private String mountPath;

    public MountTargetBindConfig setMountTargetId(String mountTargetId) {
        this.mountTargetId = mountTargetId;
        return this;
    }

    public String getMountTargetId() {
        return this.mountTargetId;
    }

    public MountTargetBindConfig setMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }

    public String getMountPath() {
        return this.mountPath;
    }

    @Override
    public String toString() {
        return "MountTargetBindConfig{" + "mountTargetId=" + mountTargetId + "\n" + "mountPath=" + mountPath + "\n" + "}";
    }

}