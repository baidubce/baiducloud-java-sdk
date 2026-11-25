package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PreCheckApiForMajorVersionUpgradeResponse extends BaseBceResponse {

    /**
    * 检查实例是否开启TDE
    */
    private String tdeStatus;

    /**
    * 检查实例是否存在sys库
    */
    private String sysdb;

    /**
    * 检查实例是否开启GTID
    */
    private String gtid;

    /**
    * 检查实例是否存在非InnoDB表
    */
    private String noninnodb;

    /**
    * 检查实例数据库是否有Fts索引
    */
    private String fts;

    /**
    * 检查实例数据库是否有event
    */
    private String event;

    /**
    * 检查实例数据库是否有trigger
    */
    private String trigger;

    public String getTdeStatus() {
        return tdeStatus;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setTdeStatus(String tdeStatus) {
        this.tdeStatus = tdeStatus;
        return this;
    }

    public String getSysdb() {
        return sysdb;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setSysdb(String sysdb) {
        this.sysdb = sysdb;
        return this;
    }

    public String getGtid() {
        return gtid;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setGtid(String gtid) {
        this.gtid = gtid;
        return this;
    }

    public String getNoninnodb() {
        return noninnodb;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setNoninnodb(String noninnodb) {
        this.noninnodb = noninnodb;
        return this;
    }

    public String getFts() {
        return fts;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setFts(String fts) {
        this.fts = fts;
        return this;
    }

    public String getEvent() {
        return event;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setEvent(String event) {
        this.event = event;
        return this;
    }

    public String getTrigger() {
        return trigger;
    }

    public PreCheckApiForMajorVersionUpgradeResponse setTrigger(String trigger) {
        this.trigger = trigger;
        return this;
    }

    @Override
    public String toString() {
        return "PreCheckApiForMajorVersionUpgradeResponse{" + "tdeStatus=" + tdeStatus + "\n" + "sysdb=" + sysdb + "\n" + "gtid=" + gtid + "\n" + "noninnodb=" + noninnodb + "\n"
                + "fts=" + fts + "\n" + "event=" + event + "\n" + "trigger=" + trigger + "\n" + "}";
    }

}
