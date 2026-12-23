package com.baidubce.rabbitmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rabbitmq.RabbitmqClient;
import com.baidubce.rabbitmq.models.CreateClusterRequest;
import com.baidubce.rabbitmq.models.Billing;
import com.baidubce.rabbitmq.models.Provisioned;
import com.baidubce.rabbitmq.models.CreateClusterResponse;
import java.util.ArrayList;

public class ExampleCreateCluster {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        // String ak = "Your Ak";
        // String sk = "Your Sk";
        // bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // String apiKey = "Your ApiKey";
        // String secretKey = "Your SecretKey";
        // bceClientConfig.setCredentials(new BceAccessTokenCredentials(apiKey, secretKey));

        // ==== API Key 鉴权 ====
        String apiKey = "Your ApiKey";
        bceClientConfig.setCredentials(new BceApiKeyCredentials(apiKey));

        RabbitmqClient client = new RabbitmqClient(bceClientConfig);
        Provisioned provisioned = new Provisioned();
        provisioned.setRabbitmqVersion("");
        provisioned.setVpcId("");
        provisioned.setSubnetIds(new ArrayList<>());
        provisioned.setSecurityGroupIds(new ArrayList<>());
        provisioned.setNodeType("");
        provisioned.setNumberOfBrokerNodes(0);
        provisioned.setDeploySetEnabled(false);
        provisioned.setStorageType("");
        provisioned.setStorageSize(0);
        provisioned.setPublicAccessEnabled(false);
        provisioned.setEncryptionInTransit(new ArrayList<>());
        provisioned.setAdminPassword("");
        Billing billing = new Billing();
        billing.setPayment("");
        billing.setTimeLength(0);
        billing.setTimeUnit("");
        billing.setAutoRenewEnabled(false);
        billing.setAutoRenewTimeLength(0);
        billing.setAutoRenewTimeUnit("");
        billing.setCouponIds(new ArrayList<>());
        billing.setIsAutoPay(false);

        provisioned.setBilling(billing);

        CreateClusterRequest createClusterRequest = new CreateClusterRequest();
        createClusterRequest.setName("");
        createClusterRequest.setDescription("");
        createClusterRequest.setMode("");
        createClusterRequest.setType("");
        createClusterRequest.setProvisioned(provisioned);
        createClusterRequest.setTags(new ArrayList<>());
        try {
            CreateClusterResponse response = client.createCluster(createClusterRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
