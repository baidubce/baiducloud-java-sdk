package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateFunctionConfigRequest;
import com.baidubce.cfc.models.UpdateFunctionConfigResponse;
import com.baidubce.cfc.models.VpcConfig;
import com.baidubce.cfc.models.Environment;
import java.util.ArrayList;

public class ExampleUpdateFunctionConfig {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        Environment environment = new Environment();
        environment.setVariables(java.util.Collections.singletonMap("key", ""));

        VpcConfig vpcConfig = new VpcConfig();
        vpcConfig.setVpcId("");
        vpcConfig.setSubnetIds(new ArrayList<>());
        vpcConfig.setSecurityGroupIds(new ArrayList<>());

        UpdateFunctionConfigRequest updateFunctionConfigRequest = new UpdateFunctionConfigRequest();
        updateFunctionConfigRequest.setFunctionName("");
        updateFunctionConfigRequest.setQualifier("");
        updateFunctionConfigRequest.setVersion("");
        updateFunctionConfigRequest.setRuntime("");
        updateFunctionConfigRequest.setDescription("");
        updateFunctionConfigRequest.setHandler("");
        updateFunctionConfigRequest.setMemorySize(0);
        updateFunctionConfigRequest.setTimeout(0);
        updateFunctionConfigRequest.setEnvironment(environment);
        updateFunctionConfigRequest.setRole("");
        updateFunctionConfigRequest.setLogType("");
        updateFunctionConfigRequest.setLogBosDir("");
        updateFunctionConfigRequest.setBlsLogSet("");
        updateFunctionConfigRequest.setDeadLetterTopic("");
        updateFunctionConfigRequest.setVpcConfig(vpcConfig);
        updateFunctionConfigRequest.setPodConcurrentQuota(0);
        updateFunctionConfigRequest.setServiceName("");
        try {
            UpdateFunctionConfigResponse response = client.updateFunctionConfig(updateFunctionConfigRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
