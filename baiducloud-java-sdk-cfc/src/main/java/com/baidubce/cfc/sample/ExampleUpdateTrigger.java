package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateTriggerRequest;
import com.baidubce.cfc.models.TriggerJwks;
import com.baidubce.cfc.models.UpdateTriggerResponse;
import com.baidubce.cfc.models.TriggerJwtConfig;
import com.baidubce.cfc.models.RelationConfiguration;
import com.baidubce.cfc.models.TriggerBearerConfig;
import java.util.ArrayList;

public class ExampleUpdateTrigger {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        RelationConfiguration data = new RelationConfiguration();
        data.setName("");
        data.setGroupID("");
        data.setApiName("");
        data.setApiID("");
        data.setGroupName("");
        data.setFunctionBrn("");
        data.setMethod("");
        data.setAuthConfig("");
        data.setProtocol("");
        data.setDeployStage("");
        data.setStageTag(new ArrayList<>());
        data.setEndpointPrefix("");
        data.setDescription("");
        data.setResourcePath("");
        data.setAuthType("");
        data.setIsBinary(false);
        data.setInternetForbidden(false);
        TriggerJwtConfig jwtConfig = new TriggerJwtConfig();
        TriggerJwks jwks = new TriggerJwks();
        jwks.setKeys(new ArrayList<>());

        jwtConfig.setJwks(jwks);
        jwtConfig.setTokenExtractors(new ArrayList<>());
        jwtConfig.setClaimMapping(new ArrayList<>());
        jwtConfig.setPathMatchMode("");
        jwtConfig.setPathPatterns(new ArrayList<>());

        data.setJwtConfig(jwtConfig);
        TriggerBearerConfig bearerConfig = new TriggerBearerConfig();
        bearerConfig.setTokens(new ArrayList<>());
        bearerConfig.setPathMatchMode("");
        bearerConfig.setPathPatterns(new ArrayList<>());

        data.setBearerConfig(bearerConfig);
        data.setBrn("");
        data.setEventType(null);
        data.setResource("");
        data.setStatus("");
        data.setPrefix("");
        data.setSuffix("");
        data.setDomains(new ArrayList<>());
        data.setDomain("");
        data.setPath("");
        data.setRemark("");
        data.setEnabled("");
        data.setInput("");
        data.setScheduleExpression("");
        data.setInstanceId("");
        data.setMcpServiceName("");
        data.setAccessPath("");
        data.setUpstreamPath("");
        data.setAuthEnabled(false);
        data.setAllowedConsumers(new ArrayList<>());
        data.setMcpServiceType("");
        data.setMcpProtocol("");
        data.setMcpServerHosts(new ArrayList<>());
        data.setCreateTime("");
        data.setLogStreamName("");
        data.setLogrecord("");
        data.setTriggerInterval("");

        UpdateTriggerRequest updateTriggerRequest = new UpdateTriggerRequest();
        updateTriggerRequest.setRelationId("");
        updateTriggerRequest.setSid("");
        updateTriggerRequest.setTarget("");
        updateTriggerRequest.setSource("");
        updateTriggerRequest.setData(data);
        try {
            UpdateTriggerResponse response = client.updateTrigger(updateTriggerRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
