package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.UpdateLogShipperRequest;
import com.baidubce.bls.models.DestConfig;
import com.baidubce.bls.models.UpdateLogShipperResponse;
import java.util.ArrayList;

public class ExampleUpdateLogShipper {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DestConfig destConfig = new DestConfig();
        destConfig.setBoSPath("");
        destConfig.setPartitionFormatTS("");
        destConfig.setPartitionFormatLogStream(false);
        destConfig.setMaxObjectSize(0);
        destConfig.setCompressType("");
        destConfig.setDeliverInterval(0);
        destConfig.setStorageFormat("");
        destConfig.setCsvHeadline(false);
        destConfig.setCsvDelimiter("");
        destConfig.setCsvQuote("");
        destConfig.setNullIdentifier("");
        destConfig.setSelectedColumnName("");
        destConfig.setSelectedColumnType("");
        destConfig.setFieldsName(new ArrayList<>());
        destConfig.setFieldsType(new ArrayList<>());
        destConfig.setShipperType("");
        destConfig.setKafkaConfig("");
        destConfig.setDestType("");
        destConfig.setLogStore("");
        destConfig.setRateLimit(0);
        destConfig.setClientCount(0);

        UpdateLogShipperRequest updateLogShipperRequest = new UpdateLogShipperRequest();
        updateLogShipperRequest.setLogShipperID("");
        updateLogShipperRequest.setProject("");
        updateLogShipperRequest.setLogShipperName("");
        updateLogShipperRequest.setDestConfig(destConfig);
        try {
            UpdateLogShipperResponse response = client.updateLogShipper(updateLogShipperRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
