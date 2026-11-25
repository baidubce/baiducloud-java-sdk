package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.ModifyConnectionInformationRequest;
import com.baidubce.rds.models.InstanceDict;

public class ExampleModifyConnectionInformation {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        InstanceDict endpointDict = new InstanceDict();
        endpointDict.setPort(0);
        endpointDict.setVnetIp("");
        endpointDict.setInetIp("");
        endpointDict.setAddress("");

        ModifyConnectionInformationRequest modifyConnectionInformationRequest = new ModifyConnectionInformationRequest();
        modifyConnectionInformationRequest.setSourceAppId("");
        modifyConnectionInformationRequest.setRoGroupId("");
        modifyConnectionInformationRequest.setRoGroupName("");
        modifyConnectionInformationRequest.setEndpoint(endpointDict);
        modifyConnectionInformationRequest.setLeastAppAmount(0);
        modifyConnectionInformationRequest.setDelayThreshold(0);
        modifyConnectionInformationRequest.setPort(0);
        modifyConnectionInformationRequest.setVnetIp("");
        modifyConnectionInformationRequest.setInetIp("");
        modifyConnectionInformationRequest.setAddress("");
        try {
            client.modifyConnectionInformation(modifyConnectionInformationRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
