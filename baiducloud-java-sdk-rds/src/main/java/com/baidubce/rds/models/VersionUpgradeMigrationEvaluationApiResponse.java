package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VersionUpgradeMigrationEvaluationApiResponse extends BaseBceResponse {

    /**
    * 迁移评估是否通过
    */
    private Boolean pass;

    /**
    * 错误信息
    */
    private String errMsg;

    public Boolean getPass() {
        return pass;
    }

    public VersionUpgradeMigrationEvaluationApiResponse setPass(Boolean pass) {
        this.pass = pass;
        return this;
    }

    public String getErrMsg() {
        return errMsg;
    }

    public VersionUpgradeMigrationEvaluationApiResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    @Override
    public String toString() {
        return "VersionUpgradeMigrationEvaluationApiResponse{" + "pass=" + pass + "\n" + "errMsg=" + errMsg + "\n" + "}";
    }

}
