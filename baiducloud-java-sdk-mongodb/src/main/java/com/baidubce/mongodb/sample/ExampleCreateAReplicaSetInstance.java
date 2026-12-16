package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.CreateAReplicaSetInstanceRequest;
import com.baidubce.mongodb.models.CreateAReplicaSetInstanceResponse;
import com.baidubce.mongodb.models.Billing;
import com.baidubce.mongodb.models.TagModel;
import com.baidubce.mongodb.models.SubnetModel;

public class ExampleCreateAReplicaSetInstance {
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

        SubnetModel subnets = new SubnetModel();
        subnets.setZoneName("");
        subnets.setSubnetId("");

        TagModel tags = new TagModel();
        tags.setTagKey("");
        tags.setTagValue("");

        CreateAReplicaSetInstanceRequest createAReplicaSetInstanceRequest = new CreateAReplicaSetInstanceRequest();
        createAReplicaSetInstanceRequest.setClientToken("");
        createAReplicaSetInstanceRequest.setBilling(billing);
        createAReplicaSetInstanceRequest.setPurchaseCount(0);
        createAReplicaSetInstanceRequest.setDbInstanceName("");
        createAReplicaSetInstanceRequest.setStorageEngine("");
        createAReplicaSetInstanceRequest.setEngineVersion("");
        createAReplicaSetInstanceRequest.setDbInstanceType("");
        createAReplicaSetInstanceRequest.setDbInstanceCpuCount(0);
        createAReplicaSetInstanceRequest.setDbInstanceMemoryCapacity(0);
        createAReplicaSetInstanceRequest.setDbInstanceStorage(0);
        createAReplicaSetInstanceRequest.setAccountPassword("");
        createAReplicaSetInstanceRequest.setDbInstanceStorageType("");
        createAReplicaSetInstanceRequest.setVotingMemberNum(0);
        createAReplicaSetInstanceRequest.setReadonlyNodeNum(0);
        createAReplicaSetInstanceRequest.setSrcDbInstanceId("");
        createAReplicaSetInstanceRequest.setBackupId("");
        createAReplicaSetInstanceRequest.setVpcId("");
        createAReplicaSetInstanceRequest.setSubnets(subnets);
        createAReplicaSetInstanceRequest.setRestoreTime("");
        createAReplicaSetInstanceRequest.setResGroupId("");
        createAReplicaSetInstanceRequest.setTags(tags);
        try {
            CreateAReplicaSetInstanceResponse response = client.createAReplicaSetInstance(createAReplicaSetInstanceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
