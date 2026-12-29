package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceOS {
    /**
     * 镜像类型。取值范围包括 [ All, System, Custom, Integration, Sharing, GpuBccSystem, GpuBccCustom, BbcSystem, BbcCustom ]
     */
    private String imageType;

    /**
     * 镜像名字。例如ubuntu-14.04.1-server-amd64-201506171832
     */
    private String imageName;

    /**
     * 操作系统类型，可选 [ linux, windows ]
     */
    private String osType;

    /**
     * 操作系统名字，可选 [ CentOS, Ubuntu, Windows Server, Debian, opensuse ]
     */
    private String osName;

    /**
     * 操作系统版本，例如14.04.1 LTS
     */
    private String osVersion;

    /**
     * 操作系统架构。例如x86_64 (64bit)
     */
    private String osArch;

    /**
     * 镜像创建时间信息，例如2015061700
     */
    private String osBuild;

    public InstanceOS setImageType(String imageType) {
        this.imageType = imageType;
        return this;
    }

    public String getImageType() {
        return this.imageType;
    }

    public InstanceOS setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }

    public String getImageName() {
        return this.imageName;
    }

    public InstanceOS setOsType(String osType) {
        this.osType = osType;
        return this;
    }

    public String getOsType() {
        return this.osType;
    }

    public InstanceOS setOsName(String osName) {
        this.osName = osName;
        return this;
    }

    public String getOsName() {
        return this.osName;
    }

    public InstanceOS setOsVersion(String osVersion) {
        this.osVersion = osVersion;
        return this;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public InstanceOS setOsArch(String osArch) {
        this.osArch = osArch;
        return this;
    }

    public String getOsArch() {
        return this.osArch;
    }

    public InstanceOS setOsBuild(String osBuild) {
        this.osBuild = osBuild;
        return this;
    }

    public String getOsBuild() {
        return this.osBuild;
    }

    @Override
    public String toString() {
        return "InstanceOS{" + "imageType=" + imageType + "\n" + "imageName=" + imageName + "\n" + "osType=" + osType + "\n" + "osName=" + osName + "\n" + "osVersion=" + osVersion
                + "\n" + "osArch=" + osArch + "\n" + "osBuild=" + osBuild + "\n" + "}";
    }

}