package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DiagnosisItem {
    /**
     * 诊断项名称
     */
    private String itemName;

    /**
     * 诊断项结果，取值范围：normal（正常）、warning（告警）、critical（严重）
     */
    private String itemStatus;

    /**
     * 异常结果中文信息
     */
    private String abnormalResult;

    public DiagnosisItem setItemName(String itemName) {
        this.itemName = itemName;
        return this;
    }

    public String getItemName() {
        return this.itemName;
    }

    public DiagnosisItem setItemStatus(String itemStatus) {
        this.itemStatus = itemStatus;
        return this;
    }

    public String getItemStatus() {
        return this.itemStatus;
    }

    public DiagnosisItem setAbnormalResult(String abnormalResult) {
        this.abnormalResult = abnormalResult;
        return this;
    }

    public String getAbnormalResult() {
        return this.abnormalResult;
    }

    @Override
    public String toString() {
        return "DiagnosisItem{" + "itemName=" + itemName + "\n" + "itemStatus=" + itemStatus + "\n" + "abnormalResult=" + abnormalResult + "\n" + "}";
    }

}