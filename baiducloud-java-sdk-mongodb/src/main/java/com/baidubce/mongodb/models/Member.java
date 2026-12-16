package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Member {
    /**
     * 
     */
    private String memberId;

    /**
     * 
     */
    private String mongoStatus;

    /**
     * 
     */
    private String mongoType;

    /**
     * 
     */
    private String readonly;

    /**
     * 
     */
    private String zoneName;

    /**
     * 
     */
    private String ip;

    /**
     * 
     */
    private String mongoHost;

    public Member setMemberId(String memberId) {
        this.memberId = memberId;
        return this;
    }

    public String getMemberId() {
        return this.memberId;
    }

    public Member setMongoStatus(String mongoStatus) {
        this.mongoStatus = mongoStatus;
        return this;
    }

    public String getMongoStatus() {
        return this.mongoStatus;
    }

    public Member setMongoType(String mongoType) {
        this.mongoType = mongoType;
        return this;
    }

    public String getMongoType() {
        return this.mongoType;
    }

    public Member setReadonly(String readonly) {
        this.readonly = readonly;
        return this;
    }

    public String getReadonly() {
        return this.readonly;
    }

    public Member setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    public String getZoneName() {
        return this.zoneName;
    }

    public Member setIp(String ip) {
        this.ip = ip;
        return this;
    }

    public String getIp() {
        return this.ip;
    }

    public Member setMongoHost(String mongoHost) {
        this.mongoHost = mongoHost;
        return this;
    }

    public String getMongoHost() {
        return this.mongoHost;
    }

    @Override
    public String toString() {
        return "Member{" + "memberId=" + memberId + "\n" + "mongoStatus=" + mongoStatus + "\n" + "mongoType=" + mongoType + "\n" + "readonly=" + readonly + "\n" + "zoneName="
                + zoneName + "\n" + "ip=" + ip + "\n" + "mongoHost=" + mongoHost + "\n" + "}";
    }

}