package com.baidubce.finance.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResourceChargeItemBill {
    /**
     * 供应商名称，默认为百度智能云
     */
    private String vendor;

    /**
     * 产品名
     */
    private String serviceType;

    /**
     * 产品中文名
     */
    private String serviceTypeName;

    /**
     * 计费类型：prepay/postpay，分别表示预付费/后付费，目前只有后付费
     */
    private String productType;

    /**
     * 区域
     */
    private String region;

    /**
     * 资源长ID
     */
    private String instanceId;

    /**
     * 资源短ID
     */
    private String shortId;

    /**
     * 计费项账单开始时间（后付费），utc时间
     */
    private String startTime;

    /**
     * 计费项账单结束时间（后付费），utc时间
     */
    private String endTime;

    /**
     * 产品中文配置
     */
    private String configurationCH;

    /**
     * 后付费计费项英文名
     */
    private String chargeItem;

    /**
     * 后付费计费项中文名
     */
    private String chargeItemDesc;

    /**
     * 用量
     */
    private String amount;

    /**
     * 用量单位
     */
    private String amountUnit;

    /**
     * 折扣用量
     */
    private String discountAmount;

    /**
     * 产品单价
     */
    private String unitPrice;

    /**
     * 价格单位
     */
    private String pricingUnit;

    /**
     * 原价
     */
    private BigDecimal catalogPrice;

    /**
     * 价格优惠
     */
    private BigDecimal promotionPrice;

    /**
     * 账单金额
     */
    private BigDecimal originPrice;

    /**
     * 应付金额
     */
    private BigDecimal financePrice;

    /**
     * 代金券金额
     */
    private BigDecimal couponPrice;

    /**
     * 折扣券金额
     */
    private BigDecimal discountCouponPrice;

    /**
     * 折扣金额
     */
    private BigDecimal discountPrice;

    /**
     * 现金折扣券金额
     */
    private BigDecimal cashEquivalentCouponPrice;

    /**
     * 销账金额
     */
    private BigDecimal sysGold;

    public ResourceChargeItemBill setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getVendor() {
        return this.vendor;
    }

    public ResourceChargeItemBill setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public ResourceChargeItemBill setServiceTypeName(String serviceTypeName) {
        this.serviceTypeName = serviceTypeName;
        return this;
    }

    public String getServiceTypeName() {
        return this.serviceTypeName;
    }

    public ResourceChargeItemBill setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getProductType() {
        return this.productType;
    }

    public ResourceChargeItemBill setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ResourceChargeItemBill setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public ResourceChargeItemBill setShortId(String shortId) {
        this.shortId = shortId;
        return this;
    }

    public String getShortId() {
        return this.shortId;
    }

    public ResourceChargeItemBill setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public ResourceChargeItemBill setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public ResourceChargeItemBill setConfigurationCH(String configurationCH) {
        this.configurationCH = configurationCH;
        return this;
    }

    public String getConfigurationCH() {
        return this.configurationCH;
    }

    public ResourceChargeItemBill setChargeItem(String chargeItem) {
        this.chargeItem = chargeItem;
        return this;
    }

    public String getChargeItem() {
        return this.chargeItem;
    }

    public ResourceChargeItemBill setChargeItemDesc(String chargeItemDesc) {
        this.chargeItemDesc = chargeItemDesc;
        return this;
    }

    public String getChargeItemDesc() {
        return this.chargeItemDesc;
    }

    public ResourceChargeItemBill setAmount(String amount) {
        this.amount = amount;
        return this;
    }

    public String getAmount() {
        return this.amount;
    }

    public ResourceChargeItemBill setAmountUnit(String amountUnit) {
        this.amountUnit = amountUnit;
        return this;
    }

    public String getAmountUnit() {
        return this.amountUnit;
    }

    public ResourceChargeItemBill setDiscountAmount(String discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public String getDiscountAmount() {
        return this.discountAmount;
    }

    public ResourceChargeItemBill setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    public String getUnitPrice() {
        return this.unitPrice;
    }

    public ResourceChargeItemBill setPricingUnit(String pricingUnit) {
        this.pricingUnit = pricingUnit;
        return this;
    }

    public String getPricingUnit() {
        return this.pricingUnit;
    }

    public ResourceChargeItemBill setCatalogPrice(BigDecimal catalogPrice) {
        this.catalogPrice = catalogPrice;
        return this;
    }

    public BigDecimal getCatalogPrice() {
        return this.catalogPrice;
    }

    public ResourceChargeItemBill setPromotionPrice(BigDecimal promotionPrice) {
        this.promotionPrice = promotionPrice;
        return this;
    }

    public BigDecimal getPromotionPrice() {
        return this.promotionPrice;
    }

    public ResourceChargeItemBill setOriginPrice(BigDecimal originPrice) {
        this.originPrice = originPrice;
        return this;
    }

    public BigDecimal getOriginPrice() {
        return this.originPrice;
    }

    public ResourceChargeItemBill setFinancePrice(BigDecimal financePrice) {
        this.financePrice = financePrice;
        return this;
    }

    public BigDecimal getFinancePrice() {
        return this.financePrice;
    }

    public ResourceChargeItemBill setCouponPrice(BigDecimal couponPrice) {
        this.couponPrice = couponPrice;
        return this;
    }

    public BigDecimal getCouponPrice() {
        return this.couponPrice;
    }

    public ResourceChargeItemBill setDiscountCouponPrice(BigDecimal discountCouponPrice) {
        this.discountCouponPrice = discountCouponPrice;
        return this;
    }

    public BigDecimal getDiscountCouponPrice() {
        return this.discountCouponPrice;
    }

    public ResourceChargeItemBill setDiscountPrice(BigDecimal discountPrice) {
        this.discountPrice = discountPrice;
        return this;
    }

    public BigDecimal getDiscountPrice() {
        return this.discountPrice;
    }

    public ResourceChargeItemBill setCashEquivalentCouponPrice(BigDecimal cashEquivalentCouponPrice) {
        this.cashEquivalentCouponPrice = cashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getCashEquivalentCouponPrice() {
        return this.cashEquivalentCouponPrice;
    }

    public ResourceChargeItemBill setSysGold(BigDecimal sysGold) {
        this.sysGold = sysGold;
        return this;
    }

    public BigDecimal getSysGold() {
        return this.sysGold;
    }

    @Override
    public String toString() {
        return "ResourceChargeItemBill{" + "vendor=" + vendor + "\n" + "serviceType=" + serviceType + "\n" + "serviceTypeName=" + serviceTypeName + "\n" + "productType="
                + productType + "\n" + "region=" + region + "\n" + "instanceId=" + instanceId + "\n" + "shortId=" + shortId + "\n" + "startTime=" + startTime + "\n" + "endTime="
                + endTime + "\n" + "configurationCH=" + configurationCH + "\n" + "chargeItem=" + chargeItem + "\n" + "chargeItemDesc=" + chargeItemDesc + "\n" + "amount=" + amount
                + "\n" + "amountUnit=" + amountUnit + "\n" + "discountAmount=" + discountAmount + "\n" + "unitPrice=" + unitPrice + "\n" + "pricingUnit=" + pricingUnit + "\n"
                + "catalogPrice=" + catalogPrice + "\n" + "promotionPrice=" + promotionPrice + "\n" + "originPrice=" + originPrice + "\n" + "financePrice=" + financePrice + "\n"
                + "couponPrice=" + couponPrice + "\n" + "discountCouponPrice=" + discountCouponPrice + "\n" + "discountPrice=" + discountPrice + "\n"
                + "cashEquivalentCouponPrice=" + cashEquivalentCouponPrice + "\n" + "sysGold=" + sysGold + "\n" + "}";
    }

}