package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BidOption {
    /**
     * 竞价模式，可取值：MARKET_PRICE_BID (随市场价出价)，(用户主动出价)
     */
    private String bidMode;

    /**
     * 竞价实例出价，bidMode=MARKET_PRICE_BID为必填项
     */
    private String bidPrice;

    /**
     * 竞价超时（单位：分钟），当超过此时间仍未竞价成功将自动取消订单并清理实例
     */
    private Integer bidTimeout;

    /**
     * 竞价实例被抢占释放时是否级联删除 EIP，默认为 false
     */
    private Boolean bidReleaseEIP;

    /**
     * 竞价实例被抢占释放时是否级联删除 CDS，默认为 false
     */
    private Boolean bidReleaseCDS;

    public BidOption setBidMode(String bidMode) {
        this.bidMode = bidMode;
        return this;
    }

    public String getBidMode() {
        return this.bidMode;
    }

    public BidOption setBidPrice(String bidPrice) {
        this.bidPrice = bidPrice;
        return this;
    }

    public String getBidPrice() {
        return this.bidPrice;
    }

    public BidOption setBidTimeout(Integer bidTimeout) {
        this.bidTimeout = bidTimeout;
        return this;
    }

    public Integer getBidTimeout() {
        return this.bidTimeout;
    }

    public BidOption setBidReleaseEIP(Boolean bidReleaseEIP) {
        this.bidReleaseEIP = bidReleaseEIP;
        return this;
    }

    public Boolean getBidReleaseEIP() {
        return this.bidReleaseEIP;
    }

    public BidOption setBidReleaseCDS(Boolean bidReleaseCDS) {
        this.bidReleaseCDS = bidReleaseCDS;
        return this;
    }

    public Boolean getBidReleaseCDS() {
        return this.bidReleaseCDS;
    }

    @Override
    public String toString() {
        return "BidOption{" + "bidMode=" + bidMode + "\n" + "bidPrice=" + bidPrice + "\n" + "bidTimeout=" + bidTimeout + "\n" + "bidReleaseEIP=" + bidReleaseEIP + "\n"
                + "bidReleaseCDS=" + bidReleaseCDS + "\n" + "}";
    }

}