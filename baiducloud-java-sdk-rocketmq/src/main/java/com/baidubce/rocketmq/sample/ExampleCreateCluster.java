package com.baidubce.rocketmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rocketmq.RocketmqClient;
import com.baidubce.rocketmq.models.CreateClusterRequest;
import com.baidubce.rocketmq.models.Billing;
import com.baidubce.rocketmq.models.Provisioned;
import com.baidubce.rocketmq.models.CreateClusterResponse;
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

        RocketmqClient client = new RocketmqClient(bceClientConfig);
        Provisioned provisioned = new Provisioned();
        provisioned.setVersion("");
        provisioned.setNumberOfBrokers(0);
        provisioned.setArch("");
        provisioned.setAclEnabled(false);
        provisioned.setEncryptionInTransit(new ArrayList<>());
        provisioned.setPayment("");
        Billing billing = new Billing();
        billing.setTimeLength(0);
        billing.setTimeUnit("");
        billing.setAutoRenewEnabled(false);
        billing.setAutoRenewTimeLength(0);
        billing.setAutoRenewTimeUnit("");
        billing.setCouponIds(new ArrayList<>());
        billing.setIsAutoPay(false);

        provisioned.setBilling(billing);
        provisioned.setZoneNames(new ArrayList<>());
        provisioned.setVpcId("");
        provisioned.setSubnetIds(new ArrayList<>());
        provisioned.setSecurityGroupIds(new ArrayList<>());
        provisioned.setNodeType("");
        provisioned.setDeploySetEnabled(false);
        provisioned.setStorageType("");
        provisioned.setStorageSize(0);
        provisioned.setPublicIpEnabled(false);
        provisioned.setPublicIpBandwidth(0);

        Billing provisionedBilling = new Billing();
        provisionedBilling.setTimeLength(0);
        provisionedBilling.setTimeUnit("");
        provisionedBilling.setAutoRenewEnabled(false);
        provisionedBilling.setAutoRenewTimeLength(0);
        provisionedBilling.setAutoRenewTimeUnit("");
        provisionedBilling.setCouponIds(new ArrayList<>());
        provisionedBilling.setIsAutoPay(false);

        CreateClusterRequest createClusterRequest = new CreateClusterRequest();
        createClusterRequest.setName("");
        createClusterRequest.setType("");
        createClusterRequest.setTags(new ArrayList<>());
        createClusterRequest.setProvisioned(provisioned);
        createClusterRequest.setProvisionedVersion("");
        createClusterRequest.setProvisionedNumberOfBrokers(0);
        createClusterRequest.setProvisionedArch("");
        createClusterRequest.setProvisionedAclEnabled(false);
        createClusterRequest.setProvisionedEncryptionInTransit(new ArrayList<>());
        createClusterRequest.setProvisionedPayment("");
        createClusterRequest.setProvisionedBilling(provisionedBilling);
        createClusterRequest.setProvisionedZoneNames(new ArrayList<>());
        createClusterRequest.setProvisionedVpcId("");
        createClusterRequest.setProvisionedSubnetIds(new ArrayList<>());
        createClusterRequest.setProvisionedSecurityGroupIds(new ArrayList<>());
        createClusterRequest.setProvisionedNodeType("");
        createClusterRequest.setProvisionedDeploySetEnabled(false);
        createClusterRequest.setProvisionedStorageType("");
        createClusterRequest.setProvisionedStorageSize(0);
        createClusterRequest.setProvisionedPublicIpEnabled(false);
        createClusterRequest.setProvisionedPublicIpBandwidth(0);
        try {
            CreateClusterResponse response = client.createCluster(createClusterRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
