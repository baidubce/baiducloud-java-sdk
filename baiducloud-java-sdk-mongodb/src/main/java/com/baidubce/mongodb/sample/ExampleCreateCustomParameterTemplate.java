package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.CreateCustomParameterTemplateRequest;
import com.baidubce.mongodb.models.Array;

public class ExampleCreateCustomParameterTemplate {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        Array parameters = new Array();
        parameters.setName("");
        parameters.setValue("");
        parameters.setUuid("");
        parameters.setInstanceName("");
        parameters.setInstanceId("");
        parameters.setInstanceUuid("");
        parameters.setRegion("");
        parameters.setZone("");
        parameters.setStatus("");
        parameters.setCreateTime("");
        parameters.setApplyTime("");
        parameters.setDeleted(false);
        parameters.setDefaultValue("");
        parameters.setCandidates("");
        parameters.setNeedRestart(false);
        parameters.setModifiable(false);
        parameters.setDescriptionChinese("");
        parameters.setDescriptionEnglish("");

        CreateCustomParameterTemplateRequest createCustomParameterTemplateRequest = new CreateCustomParameterTemplateRequest();
        createCustomParameterTemplateRequest.setName("");
        createCustomParameterTemplateRequest.setClusterType("");
        createCustomParameterTemplateRequest.setEngineVersion("");
        createCustomParameterTemplateRequest.setDescription("");
        createCustomParameterTemplateRequest.setSourceTemplateId("");
        createCustomParameterTemplateRequest.setParameters(parameters);
        createCustomParameterTemplateRequest.setParametersName("");
        createCustomParameterTemplateRequest.setParametersValue("");
        try {
            client.createCustomParameterTemplate(createCustomParameterTemplateRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
