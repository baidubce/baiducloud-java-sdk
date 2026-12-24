package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PdSchedPolicy {
    /**
     * 选填。prefill的调度策略，可选random、round_robin、prefix_aware，推荐prefix_aware
     */
    private String prefillPolicy;

    /**
     * 选填。decode的调度策略，可选random、round_robin、prefix_aware
     */
    private String decodePolicy;

    public PdSchedPolicy setPrefillPolicy(String prefillPolicy) {
        this.prefillPolicy = prefillPolicy;
        return this;
    }

    public String getPrefillPolicy() {
        return this.prefillPolicy;
    }

    public PdSchedPolicy setDecodePolicy(String decodePolicy) {
        this.decodePolicy = decodePolicy;
        return this;
    }

    public String getDecodePolicy() {
        return this.decodePolicy;
    }

    @Override
    public String toString() {
        return "PdSchedPolicy{" + "prefillPolicy=" + prefillPolicy + "\n" + "decodePolicy=" + decodePolicy + "\n" + "}";
    }

}