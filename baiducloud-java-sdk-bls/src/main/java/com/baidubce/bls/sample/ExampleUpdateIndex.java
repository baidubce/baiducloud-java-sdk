package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.UpdateIndexRequest;
import com.baidubce.bls.models.UpdateIndexResponse;
import java.util.HashMap;

public class ExampleUpdateIndex {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        UpdateIndexRequest updateIndexRequest = new UpdateIndexRequest();
        updateIndexRequest.setLogStoreName("");
        updateIndexRequest.setProject("");
        updateIndexRequest.setFulltext(false);
        updateIndexRequest.setCaseSensitive(false);
        updateIndexRequest.setIncludeChinese(false);
        updateIndexRequest.setSeparators("");
        updateIndexRequest.setFields(new HashMap<>());
        try {
            UpdateIndexResponse response = client.updateIndex(updateIndexRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
