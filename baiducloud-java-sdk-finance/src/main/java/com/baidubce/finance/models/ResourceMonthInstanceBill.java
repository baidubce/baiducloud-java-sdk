package com.baidubce.finance.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResourceMonthInstanceBill {
    /**
     * 供应商名称，默认为百度智能云
     */
    private String vendor;

    /**
     * 账单所属账户的ID
     */
    private String accountId;

    /**
     * 产品名
     */
    private String serviceType;

    /**
     * 产品中文名
     */
    private String serviceTypeName;

    /**
     * 计费类型：prepay/postpay，分别表示预付费/后付费
     */
    private String productType;

    /**
     * 区域
     */
    private String region;

    /**
     * 资源ID
     */
    private String instanceId;

    /**
     * 预付费字段，资源购买的订单id
     */
    private String orderId;

    /**
     * 预付费字段，订单类型
     */
    private String orderType;

    /**
     * 预付费字段，订单类型（中文）
     */
    private String orderTypeDesc;

    /**
     * 预付费字段，订单的支付时间，utc时间
     */
    private String orderPurchaseTime;

    /**
     * 订单创建时间（预付费）/资源账单开始时间（后付费），utc时间
     */
    private String startTime;

    /**
     * 资源账单结束时间（后付费），utc时间
     */
    private String endTime;

    /**
     * 产品中文配置
     */
    private String configurationCH;

    /**
     * 资源tag信息
     */
    private String tag;

    /**
     * 预付费服务时长
     */
    private String duration;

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
     * 折扣率，若存在多个折扣，以"/"分隔
     */
    private String discountUnit;

    /**
     * 税率
     */
    private BigDecimal tex;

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
     * 现金支付金额
     */
    private BigDecimal cash;

    /**
     * 返点支付金额
     */
    private BigDecimal rebate;

    /**
     * 账期未还金额
     */
    private BigDecimal creditCost;

    /**
     * 账期退款金额
     */
    private BigDecimal creditRefund;

    /**
     * 欠款金额
     */
    private BigDecimal debt;

    /**
     * 优惠金额
     */
    private BigDecimal noPaidPrice;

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
     * 销账金额
     */
    private BigDecimal sysGold;

    /**
     * 云商品编号
     */
    private String skuId;

    /**
     * 
     */
    private String jsonFlavor;

    /**
     * 资源类型，例如bcc_gpu/bcc_ebc，默认为serviceType字段。
     */
    private String productCategory;

    public ResourceMonthInstanceBill setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }

    public String getVendor() {
        return this.vendor;
    }

    public ResourceMonthInstanceBill setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public ResourceMonthInstanceBill setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public ResourceMonthInstanceBill setServiceTypeName(String serviceTypeName) {
        this.serviceTypeName = serviceTypeName;
        return this;
    }

    public String getServiceTypeName() {
        return this.serviceTypeName;
    }

    public ResourceMonthInstanceBill setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getProductType() {
        return this.productType;
    }

    public ResourceMonthInstanceBill setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ResourceMonthInstanceBill setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public ResourceMonthInstanceBill setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public ResourceMonthInstanceBill setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public ResourceMonthInstanceBill setOrderTypeDesc(String orderTypeDesc) {
        this.orderTypeDesc = orderTypeDesc;
        return this;
    }

    public String getOrderTypeDesc() {
        return this.orderTypeDesc;
    }

    public ResourceMonthInstanceBill setOrderPurchaseTime(String orderPurchaseTime) {
        this.orderPurchaseTime = orderPurchaseTime;
        return this;
    }

    public String getOrderPurchaseTime() {
        return this.orderPurchaseTime;
    }

    public ResourceMonthInstanceBill setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public ResourceMonthInstanceBill setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public ResourceMonthInstanceBill setConfigurationCH(String configurationCH) {
        this.configurationCH = configurationCH;
        return this;
    }

    public String getConfigurationCH() {
        return this.configurationCH;
    }

    public ResourceMonthInstanceBill setTag(String tag) {
        this.tag = tag;
        return this;
    }

    public String getTag() {
        return this.tag;
    }

    public ResourceMonthInstanceBill setDuration(String duration) {
        this.duration = duration;
        return this;
    }

    public String getDuration() {
        return this.duration;
    }

    public ResourceMonthInstanceBill setChargeItem(String chargeItem) {
        this.chargeItem = chargeItem;
        return this;
    }

    public String getChargeItem() {
        return this.chargeItem;
    }

    public ResourceMonthInstanceBill setChargeItemDesc(String chargeItemDesc) {
        this.chargeItemDesc = chargeItemDesc;
        return this;
    }

    public String getChargeItemDesc() {
        return this.chargeItemDesc;
    }

    public ResourceMonthInstanceBill setAmount(String amount) {
        this.amount = amount;
        return this;
    }

    public String getAmount() {
        return this.amount;
    }

    public ResourceMonthInstanceBill setAmountUnit(String amountUnit) {
        this.amountUnit = amountUnit;
        return this;
    }

    public String getAmountUnit() {
        return this.amountUnit;
    }

    public ResourceMonthInstanceBill setDiscountAmount(String discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    public String getDiscountAmount() {
        return this.discountAmount;
    }

    public ResourceMonthInstanceBill setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    public String getUnitPrice() {
        return this.unitPrice;
    }

    public ResourceMonthInstanceBill setPricingUnit(String pricingUnit) {
        this.pricingUnit = pricingUnit;
        return this;
    }

    public String getPricingUnit() {
        return this.pricingUnit;
    }

    public ResourceMonthInstanceBill setDiscountUnit(String discountUnit) {
        this.discountUnit = discountUnit;
        return this;
    }

    public String getDiscountUnit() {
        return this.discountUnit;
    }

    public ResourceMonthInstanceBill setTex(BigDecimal tex) {
        this.tex = tex;
        return this;
    }

    public BigDecimal getTex() {
        return this.tex;
    }

    public ResourceMonthInstanceBill setCatalogPrice(BigDecimal catalogPrice) {
        this.catalogPrice = catalogPrice;
        return this;
    }

    public BigDecimal getCatalogPrice() {
        return this.catalogPrice;
    }

    public ResourceMonthInstanceBill setPromotionPrice(BigDecimal promotionPrice) {
        this.promotionPrice = promotionPrice;
        return this;
    }

    public BigDecimal getPromotionPrice() {
        return this.promotionPrice;
    }

    public ResourceMonthInstanceBill setOriginPrice(BigDecimal originPrice) {
        this.originPrice = originPrice;
        return this;
    }

    public BigDecimal getOriginPrice() {
        return this.originPrice;
    }

    public ResourceMonthInstanceBill setFinancePrice(BigDecimal financePrice) {
        this.financePrice = financePrice;
        return this;
    }

    public BigDecimal getFinancePrice() {
        return this.financePrice;
    }

    public ResourceMonthInstanceBill setCash(BigDecimal cash) {
        this.cash = cash;
        return this;
    }

    public BigDecimal getCash() {
        return this.cash;
    }

    public ResourceMonthInstanceBill setRebate(BigDecimal rebate) {
        this.rebate = rebate;
        return this;
    }

    public BigDecimal getRebate() {
        return this.rebate;
    }

    public ResourceMonthInstanceBill setCreditCost(BigDecimal creditCost) {
        this.creditCost = creditCost;
        return this;
    }

    public BigDecimal getCreditCost() {
        return this.creditCost;
    }

    public ResourceMonthInstanceBill setCreditRefund(BigDecimal creditRefund) {
        this.creditRefund = creditRefund;
        return this;
    }

    public BigDecimal getCreditRefund() {
        return this.creditRefund;
    }

    public ResourceMonthInstanceBill setDebt(BigDecimal debt) {
        this.debt = debt;
        return this;
    }

    public BigDecimal getDebt() {
        return this.debt;
    }

    public ResourceMonthInstanceBill setNoPaidPrice(BigDecimal noPaidPrice) {
        this.noPaidPrice = noPaidPrice;
        return this;
    }

    public BigDecimal getNoPaidPrice() {
        return this.noPaidPrice;
    }

    public ResourceMonthInstanceBill setCouponPrice(BigDecimal couponPrice) {
        this.couponPrice = couponPrice;
        return this;
    }

    public BigDecimal getCouponPrice() {
        return this.couponPrice;
    }

    public ResourceMonthInstanceBill setDiscountCouponPrice(BigDecimal discountCouponPrice) {
        this.discountCouponPrice = discountCouponPrice;
        return this;
    }

    public BigDecimal getDiscountCouponPrice() {
        return this.discountCouponPrice;
    }

    public ResourceMonthInstanceBill setDiscountPrice(BigDecimal discountPrice) {
        this.discountPrice = discountPrice;
        return this;
    }

    public BigDecimal getDiscountPrice() {
        return this.discountPrice;
    }

    public ResourceMonthInstanceBill setSysGold(BigDecimal sysGold) {
        this.sysGold = sysGold;
        return this;
    }

    public BigDecimal getSysGold() {
        return this.sysGold;
    }

    public ResourceMonthInstanceBill setSkuId(String skuId) {
        this.skuId = skuId;
        return this;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public ResourceMonthInstanceBill setJsonFlavor(String jsonFlavor) {
        this.jsonFlavor = jsonFlavor;
        return this;
    }

    public String getJsonFlavor() {
        return this.jsonFlavor;
    }

    public ResourceMonthInstanceBill setProductCategory(String productCategory) {
        this.productCategory = productCategory;
        return this;
    }

    public String getProductCategory() {
        return this.productCategory;
    }

    @Override
    public String toString() {
        return "ResourceMonthInstanceBill{" + "vendor=" + vendor + "\n" + "accountId=" + accountId + "\n" + "serviceType=" + serviceType + "\n" + "serviceTypeName="
                + serviceTypeName + "\n" + "productType=" + productType + "\n" + "region=" + region + "\n" + "instanceId=" + instanceId + "\n" + "orderId=" + orderId + "\n"
                + "orderType=" + orderType + "\n" + "orderTypeDesc=" + orderTypeDesc + "\n" + "orderPurchaseTime=" + orderPurchaseTime + "\n" + "startTime=" + startTime + "\n"
                + "endTime=" + endTime + "\n" + "configurationCH=" + configurationCH + "\n" + "tag=" + tag + "\n" + "duration=" + duration + "\n" + "chargeItem=" + chargeItem
                + "\n" + "chargeItemDesc=" + chargeItemDesc + "\n" + "amount=" + amount + "\n" + "amountUnit=" + amountUnit + "\n" + "discountAmount=" + discountAmount + "\n"
                + "unitPrice=" + unitPrice + "\n" + "pricingUnit=" + pricingUnit + "\n" + "discountUnit=" + discountUnit + "\n" + "tex=" + tex + "\n" + "catalogPrice="
                + catalogPrice + "\n" + "promotionPrice=" + promotionPrice + "\n" + "originPrice=" + originPrice + "\n" + "financePrice=" + financePrice + "\n" + "cash=" + cash
                + "\n" + "rebate=" + rebate + "\n" + "creditCost=" + creditCost + "\n" + "creditRefund=" + creditRefund + "\n" + "debt=" + debt + "\n" + "noPaidPrice="
                + noPaidPrice + "\n" + "couponPrice=" + couponPrice + "\n" + "discountCouponPrice=" + discountCouponPrice + "\n" + "discountPrice=" + discountPrice + "\n"
                + "sysGold=" + sysGold + "\n" + "skuId=" + skuId + "\n" + "jsonFlavor=" + jsonFlavor + "\n" + "productCategory=" + productCategory + "\n" + "}";
    }

}