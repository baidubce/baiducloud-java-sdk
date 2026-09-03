package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.CreateFunctionRequest;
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
        code.setPublish(false);
        code.setBosBucket("");
        code.setBosObject("");

        Environment environment = new Environment();
        environment.setVariables(java.util.Collections.singletonMap("key", ""));

        VpcConfig vpcConfig = new VpcConfig();
        vpcConfig.setVpcId("");
        vpcConfig.setSubnetIds(new ArrayList<>());
        vpcConfig.setSecurityGroupIds(new ArrayList<>());

        CreateFunctionRequest createFunctionRequest = new CreateFunctionRequest();
        createFunctionRequest.setCode(code);
        createFunctionRequest.setDescription("");
        createFunctionRequest.setEnvironment(environment);
        createFunctionRequest.setFunctionName("");
        createFunctionRequest.setHandler("");
        createFunctionRequest.setMemorySize(0);
        createFunctionRequest.setRuntime("");
        createFunctionRequest.setTimeout(0);
        createFunctionRequest.setLogType("");
        createFunctionRequest.setLogBosDir("");
        createFunctionRequest.setVpcConfig(vpcConfig);
        createFunctionRequest.setDeadLetterTopic("");
        try {
            client.createFunction(createFunctionRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
