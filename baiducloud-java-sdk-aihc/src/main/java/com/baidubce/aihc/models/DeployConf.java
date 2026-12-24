package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeployConf {
    /**
     * canaryStrategy
     */
    private CanaryStrategyConf canaryStrategy;

    /**
     * schedule
     */
    private ScheduleConf schedule;

    public DeployConf setCanaryStrategy(CanaryStrategyConf canaryStrategy) {
        this.canaryStrategy = canaryStrategy;
        return this;
    }

    public CanaryStrategyConf getCanaryStrategy() {
        return this.canaryStrategy;
    }

    public DeployConf setSchedule(ScheduleConf schedule) {
        this.schedule = schedule;
        return this;
    }

    public ScheduleConf getSchedule() {
        return this.schedule;
    }

    @Override
    public String toString() {
        return "DeployConf{" + "canaryStrategy=" + canaryStrategy + "\n" + "schedule=" + schedule + "\n" + "}";
    }

}