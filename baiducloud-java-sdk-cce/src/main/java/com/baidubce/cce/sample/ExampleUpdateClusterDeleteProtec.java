package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.UpdateClusterDeleteProtecRequest;
import com.baidubce.cce.models.UpdateClusterDeleteProtecResponse;

public class ExampleUpdateClusterDeleteProtec {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        UpdateClusterDeleteProtecRequest updateClusterDeleteProtecRequest = new UpdateClusterDeleteProtecRequest();
        updateClusterDeleteProtecRequest.setClusterID("");
        updateClusterDeleteProtecRequest.setForbidDelete(false);
        try {
            UpdateClusterDeleteProtecResponse response = client.updateClusterDeleteProtec(updateClusterDeleteProtecRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
