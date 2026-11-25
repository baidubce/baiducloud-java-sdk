package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.CreateReadOnlyGroupRequest;
import com.baidubce.rds.models.CreateReadOnlyGroupResponse;

public class ExampleCreateReadOnlyGroup {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        CreateReadOnlyGroupRequest createReadOnlyGroupRequest = new CreateReadOnlyGroupRequest();
        createReadOnlyGroupRequest.setSourceAppId("");
        createReadOnlyGroupRequest.setVpcId("");
        createReadOnlyGroupRequest.setSubnetId("");
        createReadOnlyGroupRequest.setRoGroupName("");
        createReadOnlyGroupRequest.setEnableDelayOff(false);
        createReadOnlyGroupRequest.setLeastAppAmount(0);
        createReadOnlyGroupRequest.setBalanceReload(false);
        createReadOnlyGroupRequest.setBgwGroupExclusive(false);
        createReadOnlyGroupRequest.setBgwGroupId("");
        createReadOnlyGroupRequest.setEntryPort(0);
        createReadOnlyGroupRequest.setVnetIp("");
        createReadOnlyGroupRequest.setDelayThreshold(0);
        try {
            CreateReadOnlyGroupResponse response = client.createReadOnlyGroup(createReadOnlyGroupRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
