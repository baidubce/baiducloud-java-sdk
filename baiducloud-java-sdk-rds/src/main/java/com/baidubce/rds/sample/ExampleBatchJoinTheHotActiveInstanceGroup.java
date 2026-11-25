package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.BatchJoinTheHotActiveInstanceGroupRequest;
import java.util.ArrayList;

public class ExampleBatchJoinTheHotActiveInstanceGroup {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        BatchJoinTheHotActiveInstanceGroupRequest batchJoinTheHotActiveInstanceGroupRequest = new BatchJoinTheHotActiveInstanceGroupRequest();
        batchJoinTheHotActiveInstanceGroupRequest.setLeaderId("");
        batchJoinTheHotActiveInstanceGroupRequest.setFollowerIds(new ArrayList<>());
        batchJoinTheHotActiveInstanceGroupRequest.setName("");
        try {
            client.batchJoinTheHotActiveInstanceGroup(batchJoinTheHotActiveInstanceGroupRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
