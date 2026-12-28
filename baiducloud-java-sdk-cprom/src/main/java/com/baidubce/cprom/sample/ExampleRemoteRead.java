package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.RemoteReadRequest;
import com.baidubce.cprom.models.RemoteReadResponse;

public class ExampleRemoteRead {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        RemoteReadRequest remoteReadRequest = new RemoteReadRequest();
        remoteReadRequest.setRemoteReadUrl("");
        remoteReadRequest.setQuery("");
        remoteReadRequest.setStep(0);
        remoteReadRequest.setStart(0L);
        remoteReadRequest.setEnd(0L);
        try {
            RemoteReadResponse response = client.remoteRead(remoteReadRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
