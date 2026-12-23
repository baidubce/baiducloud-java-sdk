package com.baidubce.finance.models;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductMonthBillItem {
    /**
     * 产品名； all 则为全部产品。
     */
    private String serviceType;

    /**
     * 产品中文名，汇总对象中表示全部产品。
     */
    private String serviceTypeName;

    /**
     * 付费类型，汇总示例中 all 表示全部。
     */
    private String productType;

    /**
     * 账单金额。
     */
    private BigDecimal originPrice;

    /**
     * 促销优惠金额。
     */
    private BigDecimal promotionPrice;

    /**
     * 目录价。
     */
    private BigDecimal catalogPrice;

    /**
     * 应付金额。
     */
    private BigDecimal financePrice;

    /**
     * 现金支付。
     */
    private BigDecimal cash;

    /**
     * 返点支付。
     */
    private BigDecimal rebate;

    /**
     * 账期未还。
     */
    private BigDecimal creditCost;

    /**
     * 账期退款。
     */
    private BigDecimal creditRefund;

    /**
     * 账期退款抵扣。
     */
    private BigDecimal creditRefundDeduct;

    /**
     * 欠费金额。
     */
    private BigDecimal debt;

    /**
     * 优惠金额。
     */
    private BigDecimal noPaidPrice;

    /**
     * 代金券支付。
     */
    private BigDecimal couponPrice;

    /**
     * 折扣券支付。
     */
    private BigDecimal discountCouponPrice;

    /**
     * 折扣金额。
     */
    private BigDecimal discountPrice;

    /**
     * 现金等额券金额。
     */
    private BigDecimal cashEquivalentCouponPrice;

    /**
     * 销账金额。
     */
    private BigDecimal sysGold;

    /**
     * 待确认金额。
     */
    private BigDecimal unconfirmPrice;

    /**
     * 特殊调减总金额。
     */
    private BigDecimal deductPrice;

    /**
     * 现金调减退款。
     */
    private BigDecimal deductCash;

    /**
     * 返点调减退款。
     */
    private BigDecimal deductRebate;

    /**
     * 账期调减退款。
     */
    private BigDecimal deductCreditCost;

    /**
     * 代金券调减。
     */
    private BigDecimal deductCouponPrice;

    /**
     * 折扣券调减金额。
     */
    private BigDecimal deductDiscountCouponPrice;

    /**
     * 折扣调减金额。
     */
    private BigDecimal deductDiscountPrice;

    /**
     * 现金券调减金额。
     */
    private BigDecimal deductCashEquivalentCouponPrice;

    /**
     * 节省计划抵扣金额。
     */
    private BigDecimal savingPlanDeductPrice;

    /**
     * 各产品明细数组。汇总对象中为数组，明细对象中可为 null。
     */
    private List<ProductMonthBillItem> items;

    public ProductMonthBillItem setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public ProductMonthBillItem setServiceTypeName(String serviceTypeName) {
        this.serviceTypeName = serviceTypeName;
        return this;
    }

    public String getServiceTypeName() {
        return this.serviceTypeName;
    }

    public ProductMonthBillItem setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getProductType() {
        return this.productType;
    }

    public ProductMonthBillItem setOriginPrice(BigDecimal originPrice) {
        this.originPrice = originPrice;
        return this;
    }

    public BigDecimal getOriginPrice() {
        return this.originPrice;
    }

    public ProductMonthBillItem setPromotionPrice(BigDecimal promotionPrice) {
        this.promotionPrice = promotionPrice;
        return this;
    }

    public BigDecimal getPromotionPrice() {
        return this.promotionPrice;
    }

    public ProductMonthBillItem setCatalogPrice(BigDecimal catalogPrice) {
        this.catalogPrice = catalogPrice;
        return this;
    }

    public BigDecimal getCatalogPrice() {
        return this.catalogPrice;
    }

    public ProductMonthBillItem setFinancePrice(BigDecimal financePrice) {
        this.financePrice = financePrice;
        return this;
    }

    public BigDecimal getFinancePrice() {
        return this.financePrice;
    }

    public ProductMonthBillItem setCash(BigDecimal cash) {
        this.cash = cash;
        return this;
    }

    public BigDecimal getCash() {
        return this.cash;
    }

    public ProductMonthBillItem setRebate(BigDecimal rebate) {
        this.rebate = rebate;
        return this;
    }

    public BigDecimal getRebate() {
        return this.rebate;
    }

    public ProductMonthBillItem setCreditCost(BigDecimal creditCost) {
        this.creditCost = creditCost;
        return this;
    }

    public BigDecimal getCreditCost() {
        return this.creditCost;
    }

    public ProductMonthBillItem setCreditRefund(BigDecimal creditRefund) {
        this.creditRefund = creditRefund;
        return this;
    }

    public BigDecimal getCreditRefund() {
        return this.creditRefund;
    }

    public ProductMonthBillItem setCreditRefundDeduct(BigDecimal creditRefundDeduct) {
        this.creditRefundDeduct = creditRefundDeduct;
        return this;
    }

    public BigDecimal getCreditRefundDeduct() {
        return this.creditRefundDeduct;
    }

    public ProductMonthBillItem setDebt(BigDecimal debt) {
        this.debt = debt;
        return this;
    }

    public BigDecimal getDebt() {
        return this.debt;
    }

    public ProductMonthBillItem setNoPaidPrice(BigDecimal noPaidPrice) {
        this.noPaidPrice = noPaidPrice;
        return this;
    }

    public BigDecimal getNoPaidPrice() {
        return this.noPaidPrice;
    }

    public ProductMonthBillItem setCouponPrice(BigDecimal couponPrice) {
        this.couponPrice = couponPrice;
        return this;
    }

    public BigDecimal getCouponPrice() {
        return this.couponPrice;
    }

    public ProductMonthBillItem setDiscountCouponPrice(BigDecimal discountCouponPrice) {
        this.discountCouponPrice = discountCouponPrice;
        return this;
    }

    public BigDecimal getDiscountCouponPrice() {
        return this.discountCouponPrice;
    }

    public ProductMonthBillItem setDiscountPrice(BigDecimal discountPrice) {
        this.discountPrice = discountPrice;
        return this;
    }

    public BigDecimal getDiscountPrice() {
        return this.discountPrice;
    }

    public ProductMonthBillItem setCashEquivalentCouponPrice(BigDecimal cashEquivalentCouponPrice) {
        this.cashEquivalentCouponPrice = cashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getCashEquivalentCouponPrice() {
        return this.cashEquivalentCouponPrice;
    }

    public ProductMonthBillItem setSysGold(BigDecimal sysGold) {
        this.sysGold = sysGold;
        return this;
    }

    public BigDecimal getSysGold() {
        return this.sysGold;
    }

    public ProductMonthBillItem setUnconfirmPrice(BigDecimal unconfirmPrice) {
        this.unconfirmPrice = unconfirmPrice;
        return this;
    }

    public BigDecimal getUnconfirmPrice() {
        return this.unconfirmPrice;
    }

    public ProductMonthBillItem setDeductPrice(BigDecimal deductPrice) {
        this.deductPrice = deductPrice;
        return this;
    }

    public BigDecimal getDeductPrice() {
        return this.deductPrice;
    }

    public ProductMonthBillItem setDeductCash(BigDecimal deductCash) {
        this.deductCash = deductCash;
        return this;
    }

    public BigDecimal getDeductCash() {
        return this.deductCash;
    }

    public ProductMonthBillItem setDeductRebate(BigDecimal deductRebate) {
        this.deductRebate = deductRebate;
        return this;
    }

    public BigDecimal getDeductRebate() {
        return this.deductRebate;
    }

    public ProductMonthBillItem setDeductCreditCost(BigDecimal deductCreditCost) {
        this.deductCreditCost = deductCreditCost;
        return this;
    }

    public BigDecimal getDeductCreditCost() {
        return this.deductCreditCost;
    }

    public ProductMonthBillItem setDeductCouponPrice(BigDecimal deductCouponPrice) {
        this.deductCouponPrice = deductCouponPrice;
        return this;
    }

    public BigDecimal getDeductCouponPrice() {
        return this.deductCouponPrice;
    }

    public ProductMonthBillItem setDeductDiscountCouponPrice(BigDecimal deductDiscountCouponPrice) {
        this.deductDiscountCouponPrice = deductDiscountCouponPrice;
        return this;
    }

    public BigDecimal getDeductDiscountCouponPrice() {
        return this.deductDiscountCouponPrice;
    }

    public ProductMonthBillItem setDeductDiscountPrice(BigDecimal deductDiscountPrice) {
        this.deductDiscountPrice = deductDiscountPrice;
        return this;
    }

    public BigDecimal getDeductDiscountPrice() {
        return this.deductDiscountPrice;
    }

    public ProductMonthBillItem setDeductCashEquivalentCouponPrice(BigDecimal deductCashEquivalentCouponPrice) {
        this.deductCashEquivalentCouponPrice = deductCashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getDeductCashEquivalentCouponPrice() {
        return this.deductCashEquivalentCouponPrice;
    }

    public ProductMonthBillItem setSavingPlanDeductPrice(BigDecimal savingPlanDeductPrice) {
        this.savingPlanDeductPrice = savingPlanDeductPrice;
        return this;
    }

    public BigDecimal getSavingPlanDeductPrice() {
        return this.savingPlanDeductPrice;
    }

    public ProductMonthBillItem setItems(List<ProductMonthBillItem> items) {
        this.items = items;
        return this;
    }

    public List<ProductMonthBillItem> getItems() {
        return this.items;
    }

    @Override
    public String toString() {
        return "ProductMonthBillItem{" + "serviceType=" + serviceType + "\n" + "serviceTypeName=" + serviceTypeName + "\n" + "productType=" + productType + "\n" + "originPrice="
                + originPrice + "\n" + "promotionPrice=" + promotionPrice + "\n" + "catalogPrice=" + catalogPrice + "\n" + "financePrice=" + financePrice + "\n" + "cash=" + cash
                + "\n" + "rebate=" + rebate + "\n" + "creditCost=" + creditCost + "\n" + "creditRefund=" + creditRefund + "\n" + "creditRefundDeduct=" + creditRefundDeduct + "\n"
                + "debt=" + debt + "\n" + "noPaidPrice=" + noPaidPrice + "\n" + "couponPrice=" + couponPrice + "\n" + "discountCouponPrice=" + discountCouponPrice + "\n"
                + "discountPrice=" + discountPrice + "\n" + "cashEquivalentCouponPrice=" + cashEquivalentCouponPrice + "\n" + "sysGold=" + sysGold + "\n" + "unconfirmPrice="
                + unconfirmPrice + "\n" + "deductPrice=" + deductPrice + "\n" + "deductCash=" + deductCash + "\n" + "deductRebate=" + deductRebate + "\n" + "deductCreditCost="
                + deductCreditCost + "\n" + "deductCouponPrice=" + deductCouponPrice + "\n" + "deductDiscountCouponPrice=" + deductDiscountCouponPrice + "\n"
                + "deductDiscountPrice=" + deductDiscountPrice + "\n" + "deductCashEquivalentCouponPrice=" + deductCashEquivalentCouponPrice + "\n" + "savingPlanDeductPrice="
                + savingPlanDeductPrice + "\n" + "items=" + items + "\n" + "}";
    }

}