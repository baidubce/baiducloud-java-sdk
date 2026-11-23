package com.baidubce.dbsc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetMysqlTableColumnsResponse extends BaseBceResponse {

    /**
    * 表字段信息列表
    */
    private List<TableColumnItem> columns;

    public List<TableColumnItem> getColumns() {
        return columns;
    }

    public GetMysqlTableColumnsResponse setColumns(List<TableColumnItem> columns) {
        this.columns = columns;
        return this;
    }

    @Override
    public String toString() {
        return "GetMysqlTableColumnsResponse{" + "columns=" + columns + "\n" + "}";
    }

}
