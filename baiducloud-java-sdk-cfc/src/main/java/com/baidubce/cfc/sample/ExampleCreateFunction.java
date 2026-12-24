package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.CreateFunctionRequest;
import com.baidubce.cfc.models.CreateFunctionResponse;
import com.baidubce.cfc.models.VpcConfig;
import com.baidubce.cfc.models.Environment;
import com.baidubce.cfc.models.Code;
import java.util.ArrayList;

public class ExampleCreateFunction {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        Code code = new Code();
        code.setZipFile("");
        code.setBosBucket("");
        code.setBosObject("");

        Environment environment = new Environment();
        environment.setVariables(java.util.Collections.singletonMap("key", ""));

        VpcConfig vpcConfig = new VpcConfig();
        vpcConfig.setVpcId("");
        vpcConfig.setSubnetIds(new ArrayList<>());
        vpcConfig.setSecurityGroupIds(new ArrayList<>());

        CreateFunctionRequest createFunctionRequest = new CreateFunctionRequest();
        createFunctionRequest.setFunctionName("");
        createFunctionRequest.setRuntime("");
        createFunctionRequest.setCode(code);
        createFunctionRequest.setPublish(false);
        createFunctionRequest.setDescription("");
        createFunctionRequest.setHandler("");
        createFunctionRequest.setMemorySize(0);
        createFunctionRequest.setTimeout(0);
        createFunctionRequest.setEnvironment(environment);
        createFunctionRequest.setRole("");
        createFunctionRequest.setLogType("");
        createFunctionRequest.setLogBosDir("");
        createFunctionRequest.setBlsLogSet("");
        createFunctionRequest.setDeadLetterTopic("");
        createFunctionRequest.setVpcConfig(vpcConfig);
        createFunctionRequest.setPodConcurrentQuota(0);
        createFunctionRequest.setServiceName("");
        try {
            CreateFunctionResponse response = client.createFunction(createFunctionRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
