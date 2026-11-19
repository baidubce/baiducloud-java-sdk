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
     * 服务端要求该字段必传，为空时由服务端自动生成，因此未设置时默认发送空字符串
     */
    private String mountPath = "";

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