package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ImageConf {
    /**
     * 必填。镜像类型 0：预置镜像 1:ccr 2:其他
     */
    private Integer imageType;

    /**
     * 必填。镜像
     */
    private String imageUrl;

    /**
     * 选填。镜像拉取用户名
     */
    private String username;

    /**
     * 选填。镜像拉取密码
     */
    private String password;

    public ImageConf setImageType(Integer imageType) {
        this.imageType = imageType;
        return this;
    }

    public Integer getImageType() {
        return this.imageType;
    }

    public ImageConf setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public ImageConf setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getUsername() {
        return this.username;
    }

    public ImageConf setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getPassword() {
        return this.password;
    }

    @Override
    public String toString() {
        return "ImageConf{" + "imageType=" + imageType + "\n" + "imageUrl=" + imageUrl + "\n" + "username=" + username + "\n" + "password=" + password + "\n" + "}";
    }

}