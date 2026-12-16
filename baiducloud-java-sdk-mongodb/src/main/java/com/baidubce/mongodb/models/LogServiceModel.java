package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogServiceModel {
    /**
     * 
     */
    private String type;

    /**
     * 
     */
    private String status;

    public LogServiceModel setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public LogServiceModel setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    @Override
    public String toString() {
        return "LogServiceModel{" + "type=" + type + "\n" + "status=" + status + "\n" + "}";
    }

}