package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogFile {
    /**
     * 日志文件名
     */
    private String name;

    /**
     * 文件记录开始时间，格式为yyyy-MM-ddTHH:mm:ssZ
     */
    private String startTime;

    /**
     * 文件记录结束时间，格式为yyyy-MM-ddTHH:mm:ssZ
     */
    private String endTime;

    /**
     * 文件大小，单位Byte
     */
    private Integer size;

    /**
     * 日志文件下载地址
     */
    private String downloadUrl;

    /**
     * 下载地址有效期，默认86400秒
     */
    private Integer downloadExpires;

    /**
     * 下载地址失效时间，格式为yyyy-MM-ddTHH:mm:ssZ
     */
    private String downloadExpireTime;

    public LogFile setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public LogFile setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public LogFile setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public LogFile setSize(Integer size) {
        this.size = size;
        return this;
    }

    public Integer getSize() {
        return this.size;
    }

    public LogFile setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public LogFile setDownloadExpires(Integer downloadExpires) {
        this.downloadExpires = downloadExpires;
        return this;
    }

    public Integer getDownloadExpires() {
        return this.downloadExpires;
    }

    public LogFile setDownloadExpireTime(String downloadExpireTime) {
        this.downloadExpireTime = downloadExpireTime;
        return this;
    }

    public String getDownloadExpireTime() {
        return this.downloadExpireTime;
    }

    @Override
    public String toString() {
        return "LogFile{" + "name=" + name + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "size=" + size + "\n" + "downloadUrl=" + downloadUrl + "\n"
                + "downloadExpires=" + downloadExpires + "\n" + "downloadExpireTime=" + downloadExpireTime + "\n" + "}";
    }

}