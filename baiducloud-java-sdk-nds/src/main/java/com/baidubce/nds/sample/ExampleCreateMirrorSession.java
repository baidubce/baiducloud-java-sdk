package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.CreateMirrorSessionRequest;
import com.baidubce.nds.models.CreateMirrorSessionResponse;

public class ExampleCreateMirrorSession {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        CreateMirrorSessionRequest createMirrorSessionRequest = new CreateMirrorSessionRequest();
        createMirrorSessionRequest.setClientToken("");
        createMirrorSessionRequest.setName("");
        createMirrorSessionRequest.setDescription("");
        createMirrorSessionRequest.setSourceType("");
        createMirrorSessionRequest.setSourceId("");
        createMirrorSessionRequest.setSourceRootId("");
        createMirrorSessionRequest.setDestType("");
        createMirrorSessionRequest.setDestId("");
        createMirrorSessionRequest.setTrafficMirrorRuleGroupId("");
        createMirrorSessionRequest.setVni(0);
        createMirrorSessionRequest.setPacketLength(0);
        try {
            CreateMirrorSessionResponse response = client.createMirrorSession(createMirrorSessionRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
