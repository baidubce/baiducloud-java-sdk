package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PDMode {
    /**
     * 选填。是否启用PD模式，默认false
     */
    private Boolean enable;

    /**
     * 开启时填写，当前支持ic-aiak，且不支持自运维资源池
     */
    private String arch;

    /**
     * 开启时填写，prefill或decode
     */
    private String role;

    public PDMode setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public PDMode setArch(String arch) {
        this.arch = arch;
        return this;
    }

    public String getArch() {
        return this.arch;
    }

    public PDMode setRole(String role) {
        this.role = role;
        return this;
    }

    public String getRole() {
        return this.role;
    }

    @Override
    public String toString() {
        return "PDMode{" + "enable=" + enable + "\n" + "arch=" + arch + "\n" + "role=" + role + "\n" + "}";
    }

}