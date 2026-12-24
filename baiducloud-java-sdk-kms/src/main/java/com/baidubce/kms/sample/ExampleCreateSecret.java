package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.CreateSecretRequest;
import com.baidubce.kms.models.CreateSecretResponse;
import java.util.ArrayList;

public class ExampleCreateSecret {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        CreateSecretRequest createSecretRequest = new CreateSecretRequest();
        createSecretRequest.setSecreteName("");
        createSecretRequest.setSecretType("");
        createSecretRequest.setSecretData("");
        createSecretRequest.setKmsKeyId("");
        createSecretRequest.setRdsInstanceId("");
        createSecretRequest.setBccInstanceId("");
        createSecretRequest.setDescription("");
        createSecretRequest.setRotateEnable(false);
        createSecretRequest.setRotateInterval(0);
        createSecretRequest.setSecretVersion("");
        createSecretRequest.setAccounts(new ArrayList<>());
        createSecretRequest.setAccountsAccount("");
        createSecretRequest.setAccountsPassword("");
        createSecretRequest.setUserName("");
        createSecretRequest.setPassword("");
        createSecretRequest.setPrivateKey("");
        createSecretRequest.setPublicKey("");
        try {
            CreateSecretResponse response = client.createSecret(createSecretRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
