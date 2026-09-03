package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateFunctionConfigRequest;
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
        updateFunctionConfigRequest.setTimeout(0);
        updateFunctionConfigRequest.setDescription("");
        updateFunctionConfigRequest.setHandler("");
        updateFunctionConfigRequest.setRuntime("");
        updateFunctionConfigRequest.setEnvironment(environment);
        updateFunctionConfigRequest.setMemorySize(0);
        updateFunctionConfigRequest.setLogType("");
        updateFunctionConfigRequest.setLogBosDir("");
        updateFunctionConfigRequest.setVpcConfig(vpcConfig);
        updateFunctionConfigRequest.setDeadLetterTopic("");
        try {
            client.updateFunctionConfig(updateFunctionConfigRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
