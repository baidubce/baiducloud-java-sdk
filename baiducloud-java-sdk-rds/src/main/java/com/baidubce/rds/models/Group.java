package com.baidubce.rds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Group {
    /**
     * 实例组Id
     */
    private String groupId;

    /**
     * 实例名称
     */
    private String name;

    /**
     * 主实例数量
     */
    private Integer count;

    /**
     * leader
     */
    private Instance leader;

    /**
     * 从角色列表
     */
    private List<Instance> followers;

    public Group setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public Group setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Group setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    public Group setLeader(Instance leader) {
        this.leader = leader;
        return this;
    }

    public Instance getLeader() {
        return this.leader;
    }

    public Group setFollowers(List<Instance> followers) {
        this.followers = followers;
        return this;
    }

    public List<Instance> getFollowers() {
        return this.followers;
    }

    @Override
    public String toString() {
        return "Group{" + "groupId=" + groupId + "\n" + "name=" + name + "\n" + "count=" + count + "\n" + "leader=" + leader + "\n" + "followers=" + followers + "\n" + "}";
    }

}