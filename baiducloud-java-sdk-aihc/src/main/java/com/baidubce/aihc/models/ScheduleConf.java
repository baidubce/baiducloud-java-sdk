package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScheduleConf {
    /**
     * 
     */
    private String priority;

    public ScheduleConf setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    public String getPriority() {
        return this.priority;
    }

    @Override
    public String toString() {
        return "ScheduleConf{" + "priority=" + priority + "\n" + "}";
    }

}