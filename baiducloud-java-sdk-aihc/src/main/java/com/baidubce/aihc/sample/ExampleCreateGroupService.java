package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.CreateGroupServiceRequest;
import com.baidubce.aihc.models.LlmSchedulerConf;
import com.baidubce.aihc.models.CreateGroupServiceResponse;
import com.baidubce.aihc.models.GroupAiGatewayConf;
import com.baidubce.aihc.models.PublicModelConf;
import com.baidubce.aihc.models.SchedResSpec;
import com.baidubce.aihc.models.PdSchedPolicy;
import java.util.HashMap;
import java.util.ArrayList;

public class ExampleCreateGroupService {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        GroupAiGatewayConf aiGateway = new GroupAiGatewayConf();
        aiGateway.setAigwId("");
        aiGateway.setEnableAuth(false);
        aiGateway.setStrategy("");
        aiGateway.setAigwName("");
        aiGateway.setVersion("");
        aiGateway.setProtocol("");

        LlmSchedulerConf llmScheduler = new LlmSchedulerConf();
        llmScheduler.setEnable(false);
        llmScheduler.setReplicas(0);
        SchedResSpec resourceSpec = new SchedResSpec();
        resourceSpec.setCpus(0);
        resourceSpec.setMemory(0);

        llmScheduler.setResourceSpec(resourceSpec);
        llmScheduler.setPolicy("");
        PdSchedPolicy pdPolicy = new PdSchedPolicy();
        pdPolicy.setPrefillPolicy("");
        pdPolicy.setDecodePolicy("");

        llmScheduler.setPdPolicy(pdPolicy);
        llmScheduler.setInferEngine("");

        PublicModelConf publicModel = new PublicModelConf();
        publicModel.setEnable(false);
        publicModel.setModelId("");
        publicModel.setEngine("");
        publicModel.setScenario("");

        CreateGroupServiceRequest createGroupServiceRequest = new CreateGroupServiceRequest();
        createGroupServiceRequest.setClientToken("");
        createGroupServiceRequest.setGroupName("");
        createGroupServiceRequest.setAiGateway(aiGateway);
        createGroupServiceRequest.setRoles(new ArrayList<>());
        createGroupServiceRequest.setLlmScheduler(llmScheduler);
        createGroupServiceRequest.setDescription("");
        createGroupServiceRequest.setPublicModel(publicModel);
        try {
            CreateGroupServiceResponse response = client.createGroupService(createGroupServiceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
