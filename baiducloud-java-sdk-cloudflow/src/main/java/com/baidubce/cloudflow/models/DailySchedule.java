package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DailySchedule {
    /**
     * 每日开始时间，格式 HH:MM
     */
    private String start;

    /**
     * 每日结束时间，格式 HH:MM
     */
    private String end;

    public DailySchedule setStart(String start) {
        this.start = start;
        return this;
    }

    public String getStart() {
        return this.start;
    }

    public DailySchedule setEnd(String end) {
        this.end = end;
        return this;
    }

    public String getEnd() {
        return this.end;
    }

    @Override
    public String toString() {
        return "DailySchedule{" + "start=" + start + "\n" + "end=" + end + "\n" + "}";
    }

}