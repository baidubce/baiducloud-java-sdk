package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Taint {
    /**
     * Taint Key
     */
    private String key;

    /**
     * Taint Value
     */
    private String value;

    /**
     * 当Pod不容忍 Taint 时的行为，可选 [ NoSchedule, PreferNoSchedule, NoExecute ]
     */
    private String effect;

    /**
     * 添加污点的时间点，只有effect为NoExecute时使用
     */
    private String timeAdded;

    public Taint setKey(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public Taint setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public Taint setEffect(String effect) {
        this.effect = effect;
        return this;
    }

    public String getEffect() {
        return this.effect;
    }

    public Taint setTimeAdded(String timeAdded) {
        this.timeAdded = timeAdded;
        return this;
    }

    public String getTimeAdded() {
        return this.timeAdded;
    }

    @Override
    public String toString() {
        return "Taint{" + "key=" + key + "\n" + "value=" + value + "\n" + "effect=" + effect + "\n" + "timeAdded=" + timeAdded + "\n" + "}";
    }

}