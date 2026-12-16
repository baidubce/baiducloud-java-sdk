package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.ChangeTheInstanceConfigurationOfTheReplicaSetRequest;

public class ExampleChangeTheInstanceConfigurationOfTheReplicaSet {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        ChangeTheInstanceConfigurationOfTheReplicaSetRequest changeTheInstanceConfigurationOfTheReplicaSetRequest = new ChangeTheInstanceConfigurationOfTheReplicaSetRequest();
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setClientToken("");
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceId("");
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceCpuCount(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceMemoryCapacity(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceStorage(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setVotingMemberNum(0);
        try {
            client.changeTheInstanceConfigurationOfTheReplicaSet(changeTheInstanceConfigurationOfTheReplicaSetRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
