package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MinorVersionUpgradeResponse extends BaseBceResponse {

    /**
    * 当前数据库小版本。
    */
    private String curVersion;

    /**
    * 升级目标数据库小版本。
    */
    private String tarVersion;

    public String getCurVersion() {
        return curVersion;
    }

    public MinorVersionUpgradeResponse setCurVersion(String curVersion) {
        this.curVersion = curVersion;
        return this;
    }

    public String getTarVersion() {
        return tarVersion;
    }

    public MinorVersionUpgradeResponse setTarVersion(String tarVersion) {
        this.tarVersion = tarVersion;
        return this;
    }

    @Override
    public String toString() {
        return "MinorVersionUpgradeResponse{" + "curVersion=" + curVersion + "\n" + "tarVersion=" + tarVersion + "\n" + "}";
    }

}
