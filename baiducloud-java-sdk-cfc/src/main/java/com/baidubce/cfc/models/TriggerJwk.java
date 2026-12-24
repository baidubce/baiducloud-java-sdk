package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerJwk {
    /**
     * 密钥类型。
     */
    private String kty;

    /**
     * 密钥标识。
     */
    private String kid;

    /**
     * 对应的签名算法。
     */
    private String alg;

    /**
     * 密钥用途。
     */
    private String use;

    /**
     * RSA 模数。
     */
    private String n;

    /**
     * RSA 公钥指数。
     */
    private String e;

    /**
     * 曲线名称。
     */
    private String crv;

    /**
     * 公钥的横坐标。
     */
    private String x;

    /**
     * 公钥的纵坐标。
     */
    private String y;

    /**
     * 对称密钥材料，须按敏感信息保护。
     */
    private String k;

    public TriggerJwk setKty(String kty) {
        this.kty = kty;
        return this;
    }

    public String getKty() {
        return this.kty;
    }

    public TriggerJwk setKid(String kid) {
        this.kid = kid;
        return this;
    }

    public String getKid() {
        return this.kid;
    }

    public TriggerJwk setAlg(String alg) {
        this.alg = alg;
        return this;
    }

    public String getAlg() {
        return this.alg;
    }

    public TriggerJwk setUse(String use) {
        this.use = use;
        return this;
    }

    public String getUse() {
        return this.use;
    }

    public TriggerJwk setN(String n) {
        this.n = n;
        return this;
    }

    public String getN() {
        return this.n;
    }

    public TriggerJwk setE(String e) {
        this.e = e;
        return this;
    }

    public String getE() {
        return this.e;
    }

    public TriggerJwk setCrv(String crv) {
        this.crv = crv;
        return this;
    }

    public String getCrv() {
        return this.crv;
    }

    public TriggerJwk setX(String x) {
        this.x = x;
        return this;
    }

    public String getX() {
        return this.x;
    }

    public TriggerJwk setY(String y) {
        this.y = y;
        return this;
    }

    public String getY() {
        return this.y;
    }

    public TriggerJwk setK(String k) {
        this.k = k;
        return this;
    }

    public String getK() {
        return this.k;
    }

    @Override
    public String toString() {
        return "TriggerJwk{" + "kty=" + kty + "\n" + "kid=" + kid + "\n" + "alg=" + alg + "\n" + "use=" + use + "\n" + "n=" + n + "\n" + "e=" + e + "\n" + "crv=" + crv + "\n"
                + "x=" + x + "\n" + "y=" + y + "\n" + "k=" + k + "\n" + "}";
    }

}