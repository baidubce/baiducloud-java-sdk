package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTaskResponse extends BaseBceResponse {

    /**
    * 符合条件的任务总数
    */
    private Integer totalSize;

    /**
    * 本次查询使用的偏移
    */
    private Integer offset;

    /**
    * 本次实际返回的任务条数
    */
    private Integer size;

    /**
    * 任务状态列表
    */
    private List<TaskStatus> tasks;

    public Integer getTotalSize() {
        return totalSize;
    }

    public ListTaskResponse setTotalSize(Integer totalSize) {
        this.totalSize = totalSize;
        return this;
    }

    public Integer getOffset() {
        return offset;
    }

    public ListTaskResponse setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public ListTaskResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    public List<TaskStatus> getTasks() {
        return tasks;
    }

    public ListTaskResponse setTasks(List<TaskStatus> tasks) {
        this.tasks = tasks;
        return this;
    }

    @Override
    public String toString() {
        return "ListTaskResponse{" + "totalSize=" + totalSize + "\n" + "offset=" + offset + "\n" + "size=" + size + "\n" + "tasks=" + tasks + "\n" + "}";
    }

}
