package com.baidubce.rds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupInfo {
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
    private GroupMember leader;

    /**
     * 从角色
     */
    private List<GroupMember> followers;

    public GroupInfo setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public GroupInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public GroupInfo setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    public GroupInfo setLeader(GroupMember leader) {
        this.leader = leader;
        return this;
    }

    public GroupMember getLeader() {
        return this.leader;
    }

    public GroupInfo setFollowers(List<GroupMember> followers) {
        this.followers = followers;
        return this;
    }

    public List<GroupMember> getFollowers() {
        return this.followers;
    }

    @Override
    public String toString() {
        return "GroupInfo{" + "groupId=" + groupId + "\n" + "name=" + name + "\n" + "count=" + count + "\n" + "leader=" + leader + "\n" + "followers=" + followers + "\n" + "}";
    }

}