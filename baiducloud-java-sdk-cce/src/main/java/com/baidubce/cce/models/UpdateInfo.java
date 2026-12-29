package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateInfo {
    /**
     * 
     */
    private Boolean allowUpdate;

    /**
     * 
     */
    private String message;

    public UpdateInfo setAllowUpdate(Boolean allowUpdate) {
        this.allowUpdate = allowUpdate;
        return this;
    }

    public Boolean getAllowUpdate() {
        return this.allowUpdate;
    }

    public UpdateInfo setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "UpdateInfo{" + "allowUpdate=" + allowUpdate + "\n" + "message=" + message + "\n" + "}";
    }

}