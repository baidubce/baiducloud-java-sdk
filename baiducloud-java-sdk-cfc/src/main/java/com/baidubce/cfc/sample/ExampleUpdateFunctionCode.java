package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateFunctionCodeRequest;
import com.baidubce.cfc.models.UpdateFunctionCodeResponse;

public class ExampleUpdateFunctionCode {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        UpdateFunctionCodeRequest updateFunctionCodeRequest = new UpdateFunctionCodeRequest();
        updateFunctionCodeRequest.setFunctionName("");
        updateFunctionCodeRequest.setZipFile("");
        updateFunctionCodeRequest.setBosBucket("");
        updateFunctionCodeRequest.setBosObject("");
        updateFunctionCodeRequest.setPublish(false);
        updateFunctionCodeRequest.setDryRun(false);
        try {
            UpdateFunctionCodeResponse response = client.updateFunctionCode(updateFunctionCodeRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
