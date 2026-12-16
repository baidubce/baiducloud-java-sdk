package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.AddReadOnlyNodesToReplicaSetInstancesRequest;
import com.baidubce.mongodb.models.AddReadOnlyNodesToReplicaSetInstancesResponse;
import com.baidubce.mongodb.models.SubnetModel;

public class ExampleAddReadOnlyNodesToReplicaSetInstances {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        SubnetModel subnet = new SubnetModel();
        subnet.setZoneName("");
        subnet.setSubnetId("");

        AddReadOnlyNodesToReplicaSetInstancesRequest addReadOnlyNodesToReplicaSetInstancesRequest = new AddReadOnlyNodesToReplicaSetInstancesRequest();
        addReadOnlyNodesToReplicaSetInstancesRequest.setClientToken("");
        addReadOnlyNodesToReplicaSetInstancesRequest.setDbInstanceId("");
        addReadOnlyNodesToReplicaSetInstancesRequest.setReadonlyNodeNum(0);
        addReadOnlyNodesToReplicaSetInstancesRequest.setSubnet(subnet);
        try {
            AddReadOnlyNodesToReplicaSetInstancesResponse response = client.addReadOnlyNodesToReplicaSetInstances(addReadOnlyNodesToReplicaSetInstancesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
