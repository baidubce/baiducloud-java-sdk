package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTaskHostResponse extends BaseBceResponse {

    /**
    * 符合条件的主机总数
    */
    private Integer totalSize;

    /**
    * 本次查询使用的偏移
    */
    private Integer offset;

    /**
    * 本次实际返回的主机条数
    */
    private Integer size;

    /**
    * 主机列表。任务未绑定主机时为空数组
    */
    private List<InstanceStatusResponseV3> instances;

    public Integer getTotalSize() {
        return totalSize;
    }

    public ListTaskHostResponse setTotalSize(Integer totalSize) {
        this.totalSize = totalSize;
        return this;
    }

    public Integer getOffset() {
        return offset;
    }

    public ListTaskHostResponse setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public ListTaskHostResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    public List<InstanceStatusResponseV3> getInstances() {
        return instances;
    }

    public ListTaskHostResponse setInstances(List<InstanceStatusResponseV3> instances) {
        this.instances = instances;
        return this;
    }

    @Override
    public String toString() {
        return "ListTaskHostResponse{" + "totalSize=" + totalSize + "\n" + "offset=" + offset + "\n" + "size=" + size + "\n" + "instances=" + instances + "\n" + "}";
    }

}
