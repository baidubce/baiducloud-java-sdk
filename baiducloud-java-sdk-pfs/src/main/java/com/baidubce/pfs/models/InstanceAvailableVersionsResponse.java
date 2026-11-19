package com.baidubce.pfs.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceAvailableVersionsResponse extends BaseBceResponse {

    /**
    * 唯一请求 ID，每次请求都会返回
    */
    private String requestId;

    /**
    * 可用版本列表
    */
    private List<AvailableVersion> availableVersions;

    /**
    * 推荐版本号
    */
    private String premiumVersionNumber;

    /**
    * 是否已固定版本
    */
    private Boolean versionPinned;

    public String getRequestId() {
        return requestId;
    }

    public InstanceAvailableVersionsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AvailableVersion> getAvailableVersions() {
        return availableVersions;
    }

    public InstanceAvailableVersionsResponse setAvailableVersions(List<AvailableVersion> availableVersions) {
        this.availableVersions = availableVersions;
        return this;
    }

    public String getPremiumVersionNumber() {
        return premiumVersionNumber;
    }

    public InstanceAvailableVersionsResponse setPremiumVersionNumber(String premiumVersionNumber) {
        this.premiumVersionNumber = premiumVersionNumber;
        return this;
    }

    public Boolean getVersionPinned() {
        return versionPinned;
    }

    public InstanceAvailableVersionsResponse setVersionPinned(Boolean versionPinned) {
        this.versionPinned = versionPinned;
        return this;
    }

    @Override
    public String toString() {
        return "InstanceAvailableVersionsResponse{" + "requestId=" + requestId + "\n" + "availableVersions=" + availableVersions + "\n" + "premiumVersionNumber="
                + premiumVersionNumber + "\n" + "versionPinned=" + versionPinned + "\n" + "}";
    }

}
