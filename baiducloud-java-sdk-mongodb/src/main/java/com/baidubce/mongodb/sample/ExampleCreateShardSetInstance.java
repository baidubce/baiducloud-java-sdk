package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.CreateShardSetInstanceRequest;
import com.baidubce.mongodb.models.CreateShardSetInstanceResponse;
import com.baidubce.mongodb.models.Billing;
import java.util.ArrayList;

public class ExampleCreateShardSetInstance {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        Billing billing = new Billing();
        billing.setPaymentTiming("");
        billing.setReservation(null);

        CreateShardSetInstanceRequest createShardSetInstanceRequest = new CreateShardSetInstanceRequest();
        createShardSetInstanceRequest.setClientToken("");
        createShardSetInstanceRequest.setBilling(billing);
        createShardSetInstanceRequest.setPurchaseCount(0);
        createShardSetInstanceRequest.setDbInstanceName("");
        createShardSetInstanceRequest.setStorageEngine("");
        createShardSetInstanceRequest.setEngineVersion("");
        createShardSetInstanceRequest.setDbInstanceType("");
        createShardSetInstanceRequest.setMongosCount(0);
        createShardSetInstanceRequest.setMongosCpuCount(0);
        createShardSetInstanceRequest.setMongosMemoryCapacity(0);
        createShardSetInstanceRequest.setShardCount(0);
        createShardSetInstanceRequest.setShardCpuCount(0);
        createShardSetInstanceRequest.setShardMemoryCapacity(0);
        createShardSetInstanceRequest.setShardStorage(0);
        createShardSetInstanceRequest.setShardStorageType("");
        createShardSetInstanceRequest.setAccountPassword("");
        createShardSetInstanceRequest.setSrcDbInstanceId("");
        createShardSetInstanceRequest.setBackupId("");
        createShardSetInstanceRequest.setVpcId("");
        createShardSetInstanceRequest.setSubnets(new ArrayList<>());
        createShardSetInstanceRequest.setRestoreTime("");
        createShardSetInstanceRequest.setResGroupId("");
        createShardSetInstanceRequest.setTags(new ArrayList<>());
        try {
            CreateShardSetInstanceResponse response = client.createShardSetInstance(createShardSetInstanceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
