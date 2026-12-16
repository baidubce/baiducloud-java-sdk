package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.AddShardSetInstanceComponentRequest;
import com.baidubce.mongodb.models.AddShardSetInstanceComponentResponse;

public class ExampleAddShardSetInstanceComponent {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        AddShardSetInstanceComponentRequest addShardSetInstanceComponentRequest = new AddShardSetInstanceComponentRequest();
        addShardSetInstanceComponentRequest.setClientToken("");
        addShardSetInstanceComponentRequest.setDbInstanceId("");
        addShardSetInstanceComponentRequest.setNodeCpuCount(0);
        addShardSetInstanceComponentRequest.setNodeMemoryCapacity(0);
        addShardSetInstanceComponentRequest.setNodeStorage(0);
        addShardSetInstanceComponentRequest.setNodeType("");
        addShardSetInstanceComponentRequest.setPurchaseCount(0);
        try {
            AddShardSetInstanceComponentResponse response = client.addShardSetInstanceComponent(addShardSetInstanceComponentRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
