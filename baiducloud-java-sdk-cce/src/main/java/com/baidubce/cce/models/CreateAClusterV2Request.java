package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAClusterV2Request extends BaseBceRequest {

    /**
    * cluster
    */
    private ClusterSpec cluster;

    /**
    * 集群 Master 配置，支持异构组合。当集群类型为托管型时无需设置该参数
    */
    private List<InstanceSet> masters;

    /**
    * 集群 Worker 配置，支持异构组合。不设置此参数时将会创建仅有 Master 的集群
    */
    private List<InstanceSet> nodes;

    /**
    * options
    */
    private CreateClusterOptions options;

    public ClusterSpec getCluster() {
        return cluster;
    }

    public CreateAClusterV2Request setCluster(ClusterSpec cluster) {
        this.cluster = cluster;
        return this;
    }

    public List<InstanceSet> getMasters() {
        return masters;
    }

    public CreateAClusterV2Request setMasters(List<InstanceSet> masters) {
        this.masters = masters;
        return this;
    }

    public List<InstanceSet> getNodes() {
        return nodes;
    }

    public CreateAClusterV2Request setNodes(List<InstanceSet> nodes) {
        this.nodes = nodes;
        return this;
    }

    public CreateClusterOptions getOptions() {
        return options;
    }

    public CreateAClusterV2Request setOptions(CreateClusterOptions options) {
        this.options = options;
        return this;
    }

}
