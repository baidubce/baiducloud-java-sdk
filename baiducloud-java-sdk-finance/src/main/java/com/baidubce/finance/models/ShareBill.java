package com.baidubce.finance.models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ShareBill {
    /**
     * 按月查询时所属月份，格式yyyy-MM，例：2020-05。
     */
    private String billMonth;

    /**
     * 按天查询时所属天，按月查询时此项无，例：2020-05-03。
     */
    private String billDay;

    /**
     * 计费类型：prepay/postpay，分别预付费/后付费。
     */
    private String productType;

    /**
     * 预付费/后付费。
     */
    private String productTypeName;

    /**
     * 产品英文名称，例：BCC，BOS等。
     */
    private String serviceType;

    /**
     * 产品中文名。
     */
    private String serviceTypeName;

    /**
     * 资源ID。
     */
    private String instanceId;

    /**
     * 资源短ID。
     */
    private String shortId;

    /**
     * 资源管理中的资源名称。
     */
    private String instanceName;

    /**
     * 产品中文配置（后付费部分也有）。
     */
    private String configurationCH;

    /**
     * 计费项英文名（仅后付费有，预付费没有）。
     */
    private String chargeItem;

    /**
     * 计费项中文名字（仅后付费有，预付费没有）。
     */
    private String chargeItemDesc;

    /**
     * 资源tag信息。
     */
    private String tag;

    /**
     * 区域。
     */
    private String region;

    /**
     * 区域中文名称。
     */
    private String regionName;

    /**
     * 订单ID。
     */
    private String orderId;

    /**
     * 订单类型。
     */
    private String orderType;

    /**
     * 订单类型中文名称。
     */
    private String orderTypeDesc;

    /**
     * 订单创建时间，UTC 时间。
     */
    private String createTime;

    /**
     * 订单服务开始时间，UTC 时间。
     */
    private String serviceStartTime;

    /**
     * 订单服务结束时间，UTC 时间。
     */
    private String serviceEndTime;

    /**
     * 订单资源服务时长。
     */
    private String serviceTimeSpan;

    /**
     * 用量包总量。
     */
    private String capacity;

    /**
     * 账单原始金额。
     */
    private BigDecimal price;

    /**
     * 原始应付金额。
     */
    private BigDecimal financePrice;

    /**
     * 原始目录金额。
     */
    private BigDecimal catalogPrice;

    /**
     * 代金券金额。
     */
    private BigDecimal couponPrice;

    /**
     * 折扣券金额。
     */
    private BigDecimal discountCouponPrice;

    /**
     * 现金券金额。
     */
    private BigDecimal cashEquivalentCouponPrice;

    /**
     * 折扣金额。
     */
    private BigDecimal discountPrice;

    /**
     * 销账金额。
     */
    private BigDecimal sysGoldPrice;

    /**
     * 查询月份或当日的分摊价格。
     */
    private BigDecimal sharePrice;

    /**
     * 查询月份或当日的分摊应付价格。
     */
    private BigDecimal shareFinancePrice;

    /**
     * 查询月份或当日的分摊目录价格。
     */
    private BigDecimal shareCatalogPrice;

    /**
     * 查询月份或当日的分摊价格优惠。
     */
    private BigDecimal sharePromotionPrice;

    /**
     * 查询月份或当日的分摊代金券。
     */
    private BigDecimal shareCouponPrice;

    /**
     * 查询月份或当日的分摊折扣券。
     */
    private BigDecimal shareDiscountCouponPrice;

    /**
     * 查询月份或当日的分摊现金券。
     */
    private BigDecimal shareCashEquivalentCouponPrice;

    /**
     * 查询月份或当日的分摊折扣金额。
     */
    private BigDecimal shareDiscountPrice;

    /**
     * 查询月份或当日的分摊销账金额。
     */
    private BigDecimal shareSysGoldPrice;

    /**
     * 查询月份或当日的分摊用量（包括量包和所有后付费计费项）。
     */
    private BigDecimal shareAmount;

    /**
     * 查询月份或当日的实例券抵扣金额。
     */
    private BigDecimal deductPackageFinancePrice;

    /**
     * 用量单位。
     */
    private String amountUnit;

    /**
     * 查询月份或当日的分摊时长(天) （只用于CPT2、Project计费项）。
     */
    private Integer shareDays;

    /**
     * 查询月份或当日的分摊特殊调减应付价格（注意：特殊调减金额为正数）。
     */
    private BigDecimal deductShareFinancePrice;

    /**
     * 查询月份或当日的分摊特殊调减代金券（注意：特殊调减金额为正数）。
     */
    private BigDecimal deductShareCouponPrice;

    /**
     * 查询月份或当日的分摊特殊调减折扣券（注意：特殊调减金额为正数）。
     */
    private BigDecimal deductShareDiscountCouponPrice;

    /**
     * 查询月份或当日的分摊特殊调减现金券（注意：特殊调减金额为正数）。
     */
    private BigDecimal deductShareCashEquivalentCouponPrice;

    /**
     * 查询月份或当日的分摊特殊调减折扣金额（注意：特殊调减金额为正数）。
     */
    private BigDecimal deductShareDiscountPrice;

    /**
     * 争议标记：0 正常，1 已标记争议，2 已确认争议。仅曾标记争议的账单返回。
     */
    private Integer controversialItem;

    /**
     * 操作时间（最后一次变更此账单的争议标记的时间，仅被标记为争议的账单才有此字段），例：2020-05-03T01:00:00Z。
     */
    private String opTime;

    /**
     * 对争议账单进行确认的时间（仅被标记为争议账单被确认后，才会有此字段），例：2020-05-03T01:00:00Z。
     */
    private String confirmTime;

    /**
     * 云商品编号。
     */
    private String skuId;

    /**
     * 英文配置，按用户白名单开放。JSON 字符串反序列化后为数组，每项含 name、value、scale。
     */
    private String jsonFlavor;

    /**
     * 资源类型，例如bcc_gpu/bcc_ebc，用户维度白名单开放，默认为serviceType字段。
     */
    private String productCategory;

    public ShareBill setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getBillMonth() {
        return this.billMonth;
    }

    public ShareBill setBillDay(String billDay) {
        this.billDay = billDay;
        return this;
    }

    public String getBillDay() {
        return this.billDay;
    }

    public ShareBill setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getProductType() {
        return this.productType;
    }

    public ShareBill setProductTypeName(String productTypeName) {
        this.productTypeName = productTypeName;
        return this;
    }

    public String getProductTypeName() {
        return this.productTypeName;
    }

    public ShareBill setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public ShareBill setServiceTypeName(String serviceTypeName) {
        this.serviceTypeName = serviceTypeName;
        return this;
    }

    public String getServiceTypeName() {
        return this.serviceTypeName;
    }

    public ShareBill setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public ShareBill setShortId(String shortId) {
        this.shortId = shortId;
        return this;
    }

    public String getShortId() {
        return this.shortId;
    }

    public ShareBill setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public ShareBill setConfigurationCH(String configurationCH) {
        this.configurationCH = configurationCH;
        return this;
    }

    public String getConfigurationCH() {
        return this.configurationCH;
    }

    public ShareBill setChargeItem(String chargeItem) {
        this.chargeItem = chargeItem;
        return this;
    }

    public String getChargeItem() {
        return this.chargeItem;
    }

    public ShareBill setChargeItemDesc(String chargeItemDesc) {
        this.chargeItemDesc = chargeItemDesc;
        return this;
    }

    public String getChargeItemDesc() {
        return this.chargeItemDesc;
    }

    public ShareBill setTag(String tag) {
        this.tag = tag;
        return this;
    }

    public String getTag() {
        return this.tag;
    }

    public ShareBill setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ShareBill setRegionName(String regionName) {
        this.regionName = regionName;
        return this;
    }

    public String getRegionName() {
        return this.regionName;
    }

    public ShareBill setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public ShareBill setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public ShareBill setOrderTypeDesc(String orderTypeDesc) {
        this.orderTypeDesc = orderTypeDesc;
        return this;
    }

    public String getOrderTypeDesc() {
        return this.orderTypeDesc;
    }

    public ShareBill setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public ShareBill setServiceStartTime(String serviceStartTime) {
        this.serviceStartTime = serviceStartTime;
        return this;
    }

    public String getServiceStartTime() {
        return this.serviceStartTime;
    }

    public ShareBill setServiceEndTime(String serviceEndTime) {
        this.serviceEndTime = serviceEndTime;
        return this;
    }

    public String getServiceEndTime() {
        return this.serviceEndTime;
    }

    public ShareBill setServiceTimeSpan(String serviceTimeSpan) {
        this.serviceTimeSpan = serviceTimeSpan;
        return this;
    }

    public String getServiceTimeSpan() {
        return this.serviceTimeSpan;
    }

    public ShareBill setCapacity(String capacity) {
        this.capacity = capacity;
        return this;
    }

    public String getCapacity() {
        return this.capacity;
    }

    public ShareBill setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public ShareBill setFinancePrice(BigDecimal financePrice) {
        this.financePrice = financePrice;
        return this;
    }

    public BigDecimal getFinancePrice() {
        return this.financePrice;
    }

    public ShareBill setCatalogPrice(BigDecimal catalogPrice) {
        this.catalogPrice = catalogPrice;
        return this;
    }

    public BigDecimal getCatalogPrice() {
        return this.catalogPrice;
    }

    public ShareBill setCouponPrice(BigDecimal couponPrice) {
        this.couponPrice = couponPrice;
        return this;
    }

    public BigDecimal getCouponPrice() {
        return this.couponPrice;
    }

    public ShareBill setDiscountCouponPrice(BigDecimal discountCouponPrice) {
        this.discountCouponPrice = discountCouponPrice;
        return this;
    }

    public BigDecimal getDiscountCouponPrice() {
        return this.discountCouponPrice;
    }

    public ShareBill setCashEquivalentCouponPrice(BigDecimal cashEquivalentCouponPrice) {
        this.cashEquivalentCouponPrice = cashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getCashEquivalentCouponPrice() {
        return this.cashEquivalentCouponPrice;
    }

    public ShareBill setDiscountPrice(BigDecimal discountPrice) {
        this.discountPrice = discountPrice;
        return this;
    }

    public BigDecimal getDiscountPrice() {
        return this.discountPrice;
    }

    public ShareBill setSysGoldPrice(BigDecimal sysGoldPrice) {
        this.sysGoldPrice = sysGoldPrice;
        return this;
    }

    public BigDecimal getSysGoldPrice() {
        return this.sysGoldPrice;
    }

    public ShareBill setSharePrice(BigDecimal sharePrice) {
        this.sharePrice = sharePrice;
        return this;
    }

    public BigDecimal getSharePrice() {
        return this.sharePrice;
    }

    public ShareBill setShareFinancePrice(BigDecimal shareFinancePrice) {
        this.shareFinancePrice = shareFinancePrice;
        return this;
    }

    public BigDecimal getShareFinancePrice() {
        return this.shareFinancePrice;
    }

    public ShareBill setShareCatalogPrice(BigDecimal shareCatalogPrice) {
        this.shareCatalogPrice = shareCatalogPrice;
        return this;
    }

    public BigDecimal getShareCatalogPrice() {
        return this.shareCatalogPrice;
    }

    public ShareBill setSharePromotionPrice(BigDecimal sharePromotionPrice) {
        this.sharePromotionPrice = sharePromotionPrice;
        return this;
    }

    public BigDecimal getSharePromotionPrice() {
        return this.sharePromotionPrice;
    }

    public ShareBill setShareCouponPrice(BigDecimal shareCouponPrice) {
        this.shareCouponPrice = shareCouponPrice;
        return this;
    }

    public BigDecimal getShareCouponPrice() {
        return this.shareCouponPrice;
    }

    public ShareBill setShareDiscountCouponPrice(BigDecimal shareDiscountCouponPrice) {
        this.shareDiscountCouponPrice = shareDiscountCouponPrice;
        return this;
    }

    public BigDecimal getShareDiscountCouponPrice() {
        return this.shareDiscountCouponPrice;
    }

    public ShareBill setShareCashEquivalentCouponPrice(BigDecimal shareCashEquivalentCouponPrice) {
        this.shareCashEquivalentCouponPrice = shareCashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getShareCashEquivalentCouponPrice() {
        return this.shareCashEquivalentCouponPrice;
    }

    public ShareBill setShareDiscountPrice(BigDecimal shareDiscountPrice) {
        this.shareDiscountPrice = shareDiscountPrice;
        return this;
    }

    public BigDecimal getShareDiscountPrice() {
        return this.shareDiscountPrice;
    }

    public ShareBill setShareSysGoldPrice(BigDecimal shareSysGoldPrice) {
        this.shareSysGoldPrice = shareSysGoldPrice;
        return this;
    }

    public BigDecimal getShareSysGoldPrice() {
        return this.shareSysGoldPrice;
    }

    public ShareBill setShareAmount(BigDecimal shareAmount) {
        this.shareAmount = shareAmount;
        return this;
    }

    public BigDecimal getShareAmount() {
        return this.shareAmount;
    }

    public ShareBill setDeductPackageFinancePrice(BigDecimal deductPackageFinancePrice) {
        this.deductPackageFinancePrice = deductPackageFinancePrice;
        return this;
    }

    public BigDecimal getDeductPackageFinancePrice() {
        return this.deductPackageFinancePrice;
    }

    public ShareBill setAmountUnit(String amountUnit) {
        this.amountUnit = amountUnit;
        return this;
    }

    public String getAmountUnit() {
        return this.amountUnit;
    }

    public ShareBill setShareDays(Integer shareDays) {
        this.shareDays = shareDays;
        return this;
    }

    public Integer getShareDays() {
        return this.shareDays;
    }

    public ShareBill setDeductShareFinancePrice(BigDecimal deductShareFinancePrice) {
        this.deductShareFinancePrice = deductShareFinancePrice;
        return this;
    }

    public BigDecimal getDeductShareFinancePrice() {
        return this.deductShareFinancePrice;
    }

    public ShareBill setDeductShareCouponPrice(BigDecimal deductShareCouponPrice) {
        this.deductShareCouponPrice = deductShareCouponPrice;
        return this;
    }

    public BigDecimal getDeductShareCouponPrice() {
        return this.deductShareCouponPrice;
    }

    public ShareBill setDeductShareDiscountCouponPrice(BigDecimal deductShareDiscountCouponPrice) {
        this.deductShareDiscountCouponPrice = deductShareDiscountCouponPrice;
        return this;
    }

    public BigDecimal getDeductShareDiscountCouponPrice() {
        return this.deductShareDiscountCouponPrice;
    }

    public ShareBill setDeductShareCashEquivalentCouponPrice(BigDecimal deductShareCashEquivalentCouponPrice) {
        this.deductShareCashEquivalentCouponPrice = deductShareCashEquivalentCouponPrice;
        return this;
    }

    public BigDecimal getDeductShareCashEquivalentCouponPrice() {
        return this.deductShareCashEquivalentCouponPrice;
    }

    public ShareBill setDeductShareDiscountPrice(BigDecimal deductShareDiscountPrice) {
        this.deductShareDiscountPrice = deductShareDiscountPrice;
        return this;
    }

    public BigDecimal getDeductShareDiscountPrice() {
        return this.deductShareDiscountPrice;
    }

    public ShareBill setControversialItem(Integer controversialItem) {
        this.controversialItem = controversialItem;
        return this;
    }

    public Integer getControversialItem() {
        return this.controversialItem;
    }

    public ShareBill setOpTime(String opTime) {
        this.opTime = opTime;
        return this;
    }

    public String getOpTime() {
        return this.opTime;
    }

    public ShareBill setConfirmTime(String confirmTime) {
        this.confirmTime = confirmTime;
        return this;
    }

    public String getConfirmTime() {
        return this.confirmTime;
    }

    public ShareBill setSkuId(String skuId) {
        this.skuId = skuId;
        return this;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public ShareBill setJsonFlavor(String jsonFlavor) {
        this.jsonFlavor = jsonFlavor;
        return this;
    }

    public String getJsonFlavor() {
        return this.jsonFlavor;
    }

    public ShareBill setProductCategory(String productCategory) {
        this.productCategory = productCategory;
        return this;
    }

    public String getProductCategory() {
        return this.productCategory;
    }

    @Override
    public String toString() {
        return "ShareBill{" + "billMonth=" + billMonth + "\n" + "billDay=" + billDay + "\n" + "productType=" + productType + "\n" + "productTypeName=" + productTypeName + "\n"
                + "serviceType=" + serviceType + "\n" + "serviceTypeName=" + serviceTypeName + "\n" + "instanceId=" + instanceId + "\n" + "shortId=" + shortId + "\n"
                + "instanceName=" + instanceName + "\n" + "configurationCH=" + configurationCH + "\n" + "chargeItem=" + chargeItem + "\n" + "chargeItemDesc=" + chargeItemDesc
                + "\n" + "tag=" + tag + "\n" + "region=" + region + "\n" + "regionName=" + regionName + "\n" + "orderId=" + orderId + "\n" + "orderType=" + orderType + "\n"
                + "orderTypeDesc=" + orderTypeDesc + "\n" + "createTime=" + createTime + "\n" + "serviceStartTime=" + serviceStartTime + "\n" + "serviceEndTime=" + serviceEndTime
                + "\n" + "serviceTimeSpan=" + serviceTimeSpan + "\n" + "capacity=" + capacity + "\n" + "price=" + price + "\n" + "financePrice=" + financePrice + "\n"
                + "catalogPrice=" + catalogPrice + "\n" + "couponPrice=" + couponPrice + "\n" + "discountCouponPrice=" + discountCouponPrice + "\n" + "cashEquivalentCouponPrice="
                + cashEquivalentCouponPrice + "\n" + "discountPrice=" + discountPrice + "\n" + "sysGoldPrice=" + sysGoldPrice + "\n" + "sharePrice=" + sharePrice + "\n"
                + "shareFinancePrice=" + shareFinancePrice + "\n" + "shareCatalogPrice=" + shareCatalogPrice + "\n" + "sharePromotionPrice=" + sharePromotionPrice + "\n"
                + "shareCouponPrice=" + shareCouponPrice + "\n" + "shareDiscountCouponPrice=" + shareDiscountCouponPrice + "\n" + "shareCashEquivalentCouponPrice="
                + shareCashEquivalentCouponPrice + "\n" + "shareDiscountPrice=" + shareDiscountPrice + "\n" + "shareSysGoldPrice=" + shareSysGoldPrice + "\n" + "shareAmount="
                + shareAmount + "\n" + "deductPackageFinancePrice=" + deductPackageFinancePrice + "\n" + "amountUnit=" + amountUnit + "\n" + "shareDays=" + shareDays + "\n"
                + "deductShareFinancePrice=" + deductShareFinancePrice + "\n" + "deductShareCouponPrice=" + deductShareCouponPrice + "\n" + "deductShareDiscountCouponPrice="
                + deductShareDiscountCouponPrice + "\n" + "deductShareCashEquivalentCouponPrice=" + deductShareCashEquivalentCouponPrice + "\n" + "deductShareDiscountPrice="
                + deductShareDiscountPrice + "\n" + "controversialItem=" + controversialItem + "\n" + "opTime=" + opTime + "\n" + "confirmTime=" + confirmTime + "\n" + "skuId="
                + skuId + "\n" + "jsonFlavor=" + jsonFlavor + "\n" + "productCategory=" + productCategory + "\n" + "}";
    }

}