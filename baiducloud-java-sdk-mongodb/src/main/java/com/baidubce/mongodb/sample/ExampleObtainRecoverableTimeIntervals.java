package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.ObtainRecoverableTimeIntervalsRequest;
import com.baidubce.mongodb.models.ObtainRecoverableTimeIntervalsResponse;

public class ExampleObtainRecoverableTimeIntervals {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        ObtainRecoverableTimeIntervalsRequest obtainRecoverableTimeIntervalsRequest = new ObtainRecoverableTimeIntervalsRequest();
        obtainRecoverableTimeIntervalsRequest.setDbInstanceId("");
        try {
            ObtainRecoverableTimeIntervalsResponse response = client.obtainRecoverableTimeIntervals(obtainRecoverableTimeIntervalsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
