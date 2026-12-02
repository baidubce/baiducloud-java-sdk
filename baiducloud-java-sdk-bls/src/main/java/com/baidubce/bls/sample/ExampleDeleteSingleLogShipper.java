package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DeleteSingleLogShipperRequest;
import com.baidubce.bls.models.DeleteSingleLogShipperResponse;

public class ExampleDeleteSingleLogShipper {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DeleteSingleLogShipperRequest deleteSingleLogShipperRequest = new DeleteSingleLogShipperRequest();
        deleteSingleLogShipperRequest.setLogShipperID("");
        try {
            DeleteSingleLogShipperResponse response = client.deleteSingleLogShipper(deleteSingleLogShipperRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
