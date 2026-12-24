package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerClaimMapping {
    /**
     * JWT 声明名称。
     */
    private String from;

    /**
     * 转发的参数名称。
     */
    private String to;

    /**
     * 目标位置，可取 header、cookie 或 form。
     */
    private String location;

    public TriggerClaimMapping setFrom(String from) {
        this.from = from;
        return this;
    }

    public String getFrom() {
        return this.from;
    }

    public TriggerClaimMapping setTo(String to) {
        this.to = to;
        return this;
    }

    public String getTo() {
        return this.to;
    }

    public TriggerClaimMapping setLocation(String location) {
        this.location = location;
        return this;
    }

    public String getLocation() {
        return this.location;
    }

    @Override
    public String toString() {
        return "TriggerClaimMapping{" + "from=" + from + "\n" + "to=" + to + "\n" + "location=" + location + "\n" + "}";
    }

}