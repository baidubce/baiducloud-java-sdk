package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.PreCheckApiForMajorVersionUpgradeRequest;
import com.baidubce.rds.models.PreCheckApiForMajorVersionUpgradeResponse;

public class ExamplePreCheckApiForMajorVersionUpgrade {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        PreCheckApiForMajorVersionUpgradeRequest preCheckApiForMajorVersionUpgradeRequest = new PreCheckApiForMajorVersionUpgradeRequest();
        preCheckApiForMajorVersionUpgradeRequest.setInstanceId("");
        preCheckApiForMajorVersionUpgradeRequest.setCheckType("");
        try {
            PreCheckApiForMajorVersionUpgradeResponse response = client.preCheckApiForMajorVersionUpgrade(preCheckApiForMajorVersionUpgradeRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
