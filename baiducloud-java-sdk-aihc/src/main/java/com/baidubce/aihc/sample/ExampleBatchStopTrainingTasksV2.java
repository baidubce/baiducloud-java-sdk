package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.BatchStopTrainingTasksV2Request;
import com.baidubce.aihc.models.BatchStopTrainingTasksV2Response;
import java.util.ArrayList;

public class ExampleBatchStopTrainingTasksV2 {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        BatchStopTrainingTasksV2Request batchStopTrainingTasksV2Request = new BatchStopTrainingTasksV2Request();
        batchStopTrainingTasksV2Request.setJobList(new ArrayList<>());
        batchStopTrainingTasksV2Request.setJobListJobId("");
        try {
            BatchStopTrainingTasksV2Response response = client.batchStopTrainingTasksV2(batchStopTrainingTasksV2Request);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
