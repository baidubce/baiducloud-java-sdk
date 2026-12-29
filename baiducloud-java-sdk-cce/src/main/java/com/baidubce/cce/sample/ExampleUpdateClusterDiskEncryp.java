package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.UpdateClusterDiskEncrypRequest;
import com.baidubce.cce.models.ConfigureKMSEncryption;
import com.baidubce.cce.models.UpdateClusterDiskEncrypResponse;

public class ExampleUpdateClusterDiskEncryp {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        ConfigureKMSEncryption configureKMSEncryption = new ConfigureKMSEncryption();
        configureKMSEncryption.setAction("");
        configureKMSEncryption.setKmsKeyID("");

        UpdateClusterDiskEncrypRequest updateClusterDiskEncrypRequest = new UpdateClusterDiskEncrypRequest();
        updateClusterDiskEncrypRequest.setClusterID("");
        updateClusterDiskEncrypRequest.setConfigureKMSEncryption(configureKMSEncryption);
        try {
            UpdateClusterDiskEncrypResponse response = client.updateClusterDiskEncryp(updateClusterDiskEncrypRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
