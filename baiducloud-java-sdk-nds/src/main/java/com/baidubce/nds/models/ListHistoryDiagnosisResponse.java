package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListHistoryDiagnosisResponse extends BaseBceResponse {

    /**
    * 标记查询的起始位置
    */
    private String marker;

    /**
    * true表示后面还有数据，false表示已经是最后一页
    */
    private Boolean isTruncated;

    /**
    * 获取下一页所需要传递的marker值。当isTruncated为false时，该域不出现
    */
    private String nextMarker;

    /**
    * 每页包含的最大数量
    */
    private Integer maxKeys;

    /**
    * 诊断记录列表
    */
    private List<HistoryDiagnosis> historyDiagnosis;

    public String getMarker() {
        return marker;
    }

    public ListHistoryDiagnosisResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public ListHistoryDiagnosisResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListHistoryDiagnosisResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListHistoryDiagnosisResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<HistoryDiagnosis> getHistoryDiagnosis() {
        return historyDiagnosis;
    }

    public ListHistoryDiagnosisResponse setHistoryDiagnosis(List<HistoryDiagnosis> historyDiagnosis) {
        this.historyDiagnosis = historyDiagnosis;
        return this;
    }

    @Override
    public String toString() {
        return "ListHistoryDiagnosisResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "historyDiagnosis=" + historyDiagnosis + "\n" + "}";
    }

}
